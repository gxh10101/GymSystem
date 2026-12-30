package com.gym.view;

import com.gym.dao.RecordDAO;
import com.gym.entity.Record;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.List;

/**
 * 收费记录面板：按会员姓名、日期区间分页查询。
 */
public class RecordPanel extends JPanel {

    private final RecordDAO recordDAO = new RecordDAO();
    private final JTextField nameField = new JTextField(10);
    private final JTextField startField = new JTextField(10);
    private final JTextField endField = new JTextField(10);
    private final DefaultTableModel tableModel = new DefaultTableModel(
            new Object[]{"编号", "会员姓名", "手机号", "卡类型", "金额", "收款时间", "操作员"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable table = new JTable(tableModel);
    private final JLabel pageLabel = new JLabel("第 1 / 1 页，共 0 条");
    private final JButton prevBtn = new JButton("上一页");
    private final JButton nextBtn = new JButton("下一页");

    private int pageNum = 1;
    private static final int PAGE_SIZE = 5;

    public RecordPanel() {
        setBackground(Theme.BG);
        buildUI();
        refresh();
    }

    private void buildUI() {
        JPanel toolBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        Theme.card(toolBar);
        toolBar.add(new JLabel("会员姓名："));
        toolBar.add(nameField);
        toolBar.add(new JLabel("开始日期："));
        toolBar.add(startField);
        toolBar.add(new JLabel("结束日期："));
        toolBar.add(endField);
        JButton searchBtn = new JButton("查询");
        Theme.primary(searchBtn);
        Theme.secondary(prevBtn);
        Theme.secondary(nextBtn);
        toolBar.add(searchBtn);

        JPanel pageBar = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        pageBar.setBackground(Theme.BG);
        pageBar.add(prevBtn);
        pageBar.add(pageLabel);
        pageBar.add(nextBtn);

        JPanel topWrap = new JPanel(new GridLayout(2, 1));
        topWrap.add(toolBar);
        topWrap.add(pageBar);

        table.setRowHeight(24);
        add(topWrap, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        searchBtn.addActionListener(e -> {
            pageNum = 1;
            refresh();
        });
        prevBtn.addActionListener(e -> {
            if (pageNum > 1) {
                pageNum--;
                refresh();
            }
        });
        nextBtn.addActionListener(e -> {
            int totalPages = Math.max(1, (recordDAO.count(nameField.getText(), startField.getText(), endField.getText())
                    + PAGE_SIZE - 1) / PAGE_SIZE);
            if (pageNum < totalPages) {
                pageNum++;
                refresh();
            }
        });
    }

    public void refresh() {
        List<Record> list = recordDAO.searchRecord(nameField.getText(), startField.getText(),
                endField.getText(), pageNum, PAGE_SIZE);
        tableModel.setRowCount(0);
        for (Record r : list) {
            tableModel.addRow(new Object[]{
                    r.getId(), r.getMemberName(), r.getPhone(), r.getCardType(),
                    r.getMoney(), r.getPayTime(), r.getOperator()
            });
        }
        int total = recordDAO.count(nameField.getText(), startField.getText(), endField.getText());
        int totalPages = Math.max(1, (total + PAGE_SIZE - 1) / PAGE_SIZE);
        pageLabel.setText("第 " + pageNum + " / " + totalPages + " 页，共 " + total + " 条");
        prevBtn.setEnabled(pageNum > 1);
        nextBtn.setEnabled(pageNum < totalPages);
    }

    private JFrame getFrame() {
        return (JFrame) SwingUtilities.getWindowAncestor(this);
    }
}
