package com.gym.view;

import com.gym.dao.CoachDAO;
import com.gym.entity.Booking;
import com.gym.entity.Coach;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * 私教预约面板：私教墙、选择日期时段、我的预约。
 */
public class CoachPanel extends JPanel {

    private final CoachDAO coachDAO = new CoachDAO();
    private final JComboBox<Coach> coachBox = new JComboBox<>();
    private final JComboBox<String> dateBox = new JComboBox<>();
    private final JComboBox<String> slotBox = new JComboBox<>();
    private final DefaultTableModel tableModel = new DefaultTableModel(
            new Object[]{"教练", "专长", "日期", "时段"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable table = new JTable(tableModel);

    public CoachPanel() {
        setBackground(Theme.BG);
        buildUI();
        reloadBookings();
    }

    private void buildUI() {
        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        Theme.card(form);
        form.add(new JLabel("私教墙："));
        for (Coach c : coachDAO.listCoaches()) {
            coachBox.addItem(c);
        }
        form.add(coachBox);

        form.add(new JLabel("选择日期："));
        DateTimeFormatter fmt = DateTimeFormatter.ISO_LOCAL_DATE;
        DateTimeFormatter labelFmt = DateTimeFormatter.ofPattern("MM/dd");
        LocalDate today = LocalDate.now();
        for (int i = 0; i < 5; i++) {
            LocalDate d = today.plusDays(i);
            String label = (i == 0 ? "今天" : "") + d.format(labelFmt);
            dateBox.addItem(label + "|" + d.format(fmt));
        }
        form.add(dateBox);

        form.add(new JLabel("选择时段："));
        for (String s : CoachDAO.SLOTS) {
            slotBox.addItem(s);
        }
        form.add(slotBox);

        JButton bookBtn = new JButton("立即预约");
        Theme.primary(bookBtn);
        form.add(bookBtn);

        table.setRowHeight(24);
        JPanel wrap = new JPanel(new BorderLayout());
        wrap.add(form, BorderLayout.NORTH);
        wrap.add(new JScrollPane(table), BorderLayout.CENTER);
        add(wrap, BorderLayout.CENTER);

        bookBtn.addActionListener(e -> doBook());
    }

    public void refresh() {
        reloadBookings();
    }

    private void doBook() {
        Coach coach = (Coach) coachBox.getSelectedItem();
        if (coach == null) {
            MsgUtil.warn(getFrame(), "请先选择教练！");
            return;
        }
        String dateItem = (String) dateBox.getSelectedItem();
        String date = dateItem == null ? "" : dateItem.split("\\|")[1];
        String slot = (String) slotBox.getSelectedItem();
        coachDAO.addBooking(coach, date, slot);
        MsgUtil.info(getFrame(), "预约成功：" + coach.getName() + " " + date + " " + slot);
        reloadBookings();
    }

    private void reloadBookings() {
        tableModel.setRowCount(0);
        List<Booking> bookings = coachDAO.listBookings();
        for (Booking b : bookings) {
            tableModel.addRow(new Object[]{
                    b.getEmoji() + " " + b.getCoachName(), b.getSpecialty(), b.getDate(), b.getSlot()
            });
        }
    }

    private JFrame getFrame() {
        return (JFrame) SwingUtilities.getWindowAncestor(this);
    }
}
