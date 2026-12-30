package com.gym.view;

import com.gym.dao.CardDAO;
import com.gym.dao.CardTypeCatalog;
import com.gym.dao.MemberDAO;
import com.gym.dao.RecordDAO;
import com.gym.entity.Member;

import javax.swing.JButton;
import javax.swing.JComboBox;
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
 * 会员管理面板：搜索、分页、新增、修改、删除。
 */
public class MemberPanel extends JPanel {

    private final MemberDAO memberDAO = new MemberDAO();
    private final CardDAO cardDAO = new CardDAO();
    private final RecordDAO recordDAO = new RecordDAO();
    private final JTextField keywordField = new JTextField(12);
    private final JComboBox<String> typeBox = new JComboBox<>();
    private final DefaultTableModel tableModel = new DefaultTableModel(
            new Object[]{"编号", "姓名", "性别", "手机号", "办卡时间", "卡类型", "到期时间", "备注"}, 0) {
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
    private Member selected;
    private List<Member> currentPage;

    public MemberPanel() {
        setBackground(Theme.BG);
        buildUI();
        reload();
    }

    private void buildUI() {
        // 查询工具条
        JPanel toolBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        Theme.card(toolBar);
        toolBar.add(new JLabel("关键字："));
        toolBar.add(keywordField);
        typeBox.addItem("全部");
        CardTypeCatalog.names().forEach(typeBox::addItem);
        toolBar.add(new JLabel("卡类型："));
        toolBar.add(typeBox);
        JButton searchBtn = new JButton("查询");
        JButton addBtn = new JButton("新增");
        JButton editBtn = new JButton("修改");
        JButton delBtn = new JButton("删除");
        Theme.primary(searchBtn);
        Theme.primary(addBtn);
        Theme.primary(editBtn);
        Theme.primary(delBtn);
        Theme.secondary(prevBtn);
        Theme.secondary(nextBtn);
        toolBar.add(searchBtn);
        toolBar.add(addBtn);
        toolBar.add(editBtn);
        toolBar.add(delBtn);

        // 分页栏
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
            reload();
        });
        addBtn.addActionListener(e -> new MemberAddDialog(getFrame(), memberDAO, this).setVisible(true));
        editBtn.addActionListener(e -> doEdit());
        delBtn.addActionListener(e -> doDelete());
        prevBtn.addActionListener(e -> {
            if (pageNum > 1) {
                pageNum--;
                reload();
            }
        });
        nextBtn.addActionListener(e -> {
            int totalPages = Math.max(1, (memberDAO.count(keyword(), type()) + PAGE_SIZE - 1) / PAGE_SIZE);
            if (pageNum < totalPages) {
                pageNum++;
                reload();
            }
        });

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0 && currentPage != null && row < currentPage.size()) {
                selected = currentPage.get(row);
            }
        });
    }

    private String keyword() {
        return keywordField.getText();
    }

    private String type() {
        return (String) typeBox.getSelectedItem();
    }

    public void reload() {
        currentPage = memberDAO.search(keyword(), type(), pageNum, PAGE_SIZE);
        tableModel.setRowCount(0);
        for (Member m : currentPage) {
            tableModel.addRow(new Object[]{
                    m.getId(), m.getName(), m.getGender(), m.getPhone(),
                    m.getJoinTime(), m.getType(), m.getExpireTime(), m.getRemark()
            });
        }
        int total = memberDAO.count(keyword(), type());
        int totalPages = Math.max(1, (total + PAGE_SIZE - 1) / PAGE_SIZE);
        pageLabel.setText("第 " + pageNum + " / " + totalPages + " 页，共 " + total + " 条");
        prevBtn.setEnabled(pageNum > 1);
        nextBtn.setEnabled(pageNum < totalPages);
        selected = null;
    }

    private void doEdit() {
        if (selected == null) {
            MsgUtil.warn(getFrame(), "请先在表格中选择要修改的会员！");
            return;
        }
        new MemberEditDialog(getFrame(), memberDAO, selected, this).setVisible(true);
    }

    private void doDelete() {
        if (selected == null) {
            MsgUtil.warn(getFrame(), "请先在表格中选择要删除的会员！");
            return;
        }
        if (!MsgUtil.confirm(getFrame(), "确定删除会员【" + selected.getName() + "】吗？")) {
            return;
        }
        memberDAO.delete(selected.getId());
        cardDAO.removeByMemberId(selected.getId());
        recordDAO.removeByMemberName(selected.getName());
        MsgUtil.info(getFrame(), "删除成功！相关会员卡与收费记录已同步清理。");
        reload();
    }

    private JFrame getFrame() {
        return (JFrame) SwingUtilities.getWindowAncestor(this);
    }
}
