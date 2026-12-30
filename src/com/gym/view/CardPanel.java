package com.gym.view;

import com.gym.dao.CardDAO;
import com.gym.dao.MemberDAO;
import com.gym.entity.Card;
import com.gym.entity.CardType;
import com.gym.entity.Member;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.List;

/**
 * 办卡管理面板：选择会员、卡种（联动价格与期限）、填写金额与到期时间，完成办卡。
 */
public class CardPanel extends JPanel {

    private final CardDAO cardDAO = new CardDAO();
    private final MemberDAO memberDAO = new MemberDAO();
    private final JComboBox<Member> memberBox = new JComboBox<>();
    private final JComboBox<CardType> typeBox = new JComboBox<>();
    private final JTextField moneyField = new JTextField(10);
    private final JTextField expireField = new JTextField(12);
    private final JLabel infoLabel = new JLabel("");
    private final DefaultTableModel tableModel = new DefaultTableModel(
            new Object[]{"卡号", "会员编号", "会员姓名", "卡类型", "金额", "到期时间", "开卡时间"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable table = new JTable(tableModel);

    public CardPanel() {
        setBackground(Theme.BG);
        buildUI();
        reloadMembers();
        reloadCards();
    }

    private void buildUI() {
        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        Theme.card(form);
        form.add(new JLabel("选择会员："));
        memberBox.setRenderer(new javax.swing.DefaultListCellRenderer() {
            @Override
            public java.awt.Component getListCellRendererComponent(JList<?> list, Object value,
                                                                    int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Member m) {
                    setText(m.getId() + " - " + m.getName());
                }
                return this;
            }
        });
        form.add(memberBox);

        form.add(new JLabel("卡种："));
        for (CardType t : com.gym.dao.CardTypeCatalog.list()) {
            typeBox.addItem(t);
        }
        form.add(typeBox);

        form.add(new JLabel("金额："));
        form.add(moneyField);
        form.add(new JLabel("到期日期："));
        form.add(expireField);
        form.add(infoLabel);
        JButton issueBtn = new JButton("办卡");
        Theme.primary(issueBtn);
        form.add(issueBtn);

        table.setRowHeight(24);
        JPanel wrap = new JPanel(new BorderLayout());
        wrap.add(form, BorderLayout.NORTH);
        wrap.add(new JScrollPane(table), BorderLayout.CENTER);
        add(wrap, BorderLayout.CENTER);

        typeBox.addActionListener(e -> fillByCardType());
        issueBtn.addActionListener(e -> doIssue());
        fillByCardType();
    }

    private void fillByCardType() {
        CardType t = (CardType) typeBox.getSelectedItem();
        if (t == null) return;
        moneyField.setText(String.valueOf(t.getPrice()));
        expireField.setText(CardDAO.defaultExpire(t.getName()));
        infoLabel.setText("期限 " + t.getDays() + " 天 · 原价 ¥" + t.getOriginalPrice());
    }

    public void refresh() {
        reloadMembers();
        reloadCards();
    }

    private void reloadMembers() {
        memberBox.removeAllItems();
        List<Member> members = memberDAO.listAll();
        for (Member m : members) {
            memberBox.addItem(m);
        }
    }

    private void reloadCards() {
        tableModel.setRowCount(0);
        for (Card c : cardDAO.listAll()) {
            tableModel.addRow(new Object[]{
                    c.getId(), c.getMemberId(), c.getMemberName(), c.getCardType(),
                    c.getMoney(), c.getExpireTime(), c.getCreateTime()
            });
        }
    }

    private void doIssue() {
        Member member = (Member) memberBox.getSelectedItem();
        if (member == null) {
            MsgUtil.warn(getFrame(), "请先选择会员！");
            return;
        }
        CardType cardType = (CardType) typeBox.getSelectedItem();
        String moneyText = moneyField.getText().trim();
        double money;
        try {
            money = Double.parseDouble(moneyText);
            if (money <= 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            MsgUtil.warn(getFrame(), "请输入有效的金额！");
            return;
        }
        String expire = expireField.getText().trim();
        boolean ok = cardDAO.addCard(member.getId(), cardType.getName(), money, expire);
        if (ok) {
            MsgUtil.info(getFrame(), "办卡成功！" + cardType.getName() + " ¥" + money + "，已生成收费记录。");
            reloadMembers();
            reloadCards();
        } else {
            MsgUtil.error(getFrame(), "办卡失败：未找到对应会员！");
        }
    }

    private JFrame getFrame() {
        return (JFrame) SwingUtilities.getWindowAncestor(this);
    }
}
