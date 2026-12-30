package com.gym.view;

import com.gym.dao.CardDAO;
import com.gym.dao.CardTypeCatalog;
import com.gym.dao.MemberDAO;
import com.gym.entity.Member;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.time.LocalDate;

/**
 * 新增会员对话框。
 */
public class MemberAddDialog extends JDialog {

    private final JTextField nameField = new JTextField(16);
    private final JRadioButton maleBtn = new JRadioButton("男", true);
    private final JRadioButton femaleBtn = new JRadioButton("女");
    private final JTextField phoneField = new JTextField(16);
    private final JComboBox<String> typeBox = new JComboBox<>();
    private final JTextField expireField = new JTextField(16);
    private final JTextField remarkField = new JTextField(16);
    private final MemberDAO memberDAO;
    private final MemberPanel panel;

    public MemberAddDialog(JFrame parent, MemberDAO memberDAO, MemberPanel panel) {
        super(parent, "新增会员", true);
        this.memberDAO = memberDAO;
        this.panel = panel;
        buildUI();
        setSize(380, 360);
        setLocationRelativeTo(parent);
    }

    private void buildUI() {
        JPanel form = new JPanel(new GridLayout(6, 2, 10, 10));
        CardTypeCatalog.names().forEach(typeBox::addItem);
        typeBox.addActionListener(e -> expireField.setText(CardDAO.defaultExpire((String) typeBox.getSelectedItem())));
        form.add(new JLabel("姓名："));
        form.add(nameField);

        JPanel gender = new JPanel(new FlowLayout(FlowLayout.LEFT));
        ButtonGroup group = new ButtonGroup();
        group.add(maleBtn);
        group.add(femaleBtn);
        gender.add(maleBtn);
        gender.add(femaleBtn);
        form.add(new JLabel("性别："));
        form.add(gender);

        form.add(new JLabel("手机号："));
        form.add(phoneField);
        form.add(new JLabel("卡类型："));
        form.add(typeBox);
        form.add(new JLabel("到期日期："));
        form.add(expireField);
        form.add(new JLabel("备注："));
        form.add(remarkField);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        JButton saveBtn = new JButton("保存");
        JButton cancelBtn = new JButton("取消");
        Theme.primary(saveBtn);
        Theme.secondary(cancelBtn);
        btnPanel.add(saveBtn);
        btnPanel.add(cancelBtn);

        add(form, BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);

        saveBtn.addActionListener(e -> doSave());
        cancelBtn.addActionListener(e -> dispose());
    }

    private void doSave() {
        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();
        String expire = expireField.getText().trim();
        if (name.isEmpty() || phone.isEmpty()) {
            MsgUtil.warn(this == null ? null : (JFrame) getOwner(), "姓名和手机号不能为空！");
            return;
        }
        if (memberDAO.getByPhone(phone) != null) {
            MsgUtil.warn((JFrame) getOwner(), "该手机号已存在，请勿重复录入！");
            return;
        }
        Member member = new Member();
        member.setName(name);
        member.setGender(maleBtn.isSelected() ? "男" : "女");
        member.setPhone(phone);
        member.setType((String) typeBox.getSelectedItem());
        member.setExpireTime(expire.isEmpty() ? LocalDate.now().plusMonths(1).toString() : expire);
        member.setJoinTime(LocalDate.now().toString());
        member.setRemark(remarkField.getText().trim());
        memberDAO.add(member);
        MsgUtil.info((JFrame) getOwner(), "会员【" + name + "】添加成功！");
        dispose();
        panel.reload();
    }
}
