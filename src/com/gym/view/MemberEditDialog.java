package com.gym.view;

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

/**
 * 修改会员对话框。
 */
public class MemberEditDialog extends JDialog {

    private final JTextField nameField = new JTextField(16);
    private final JRadioButton maleBtn = new JRadioButton("男");
    private final JRadioButton femaleBtn = new JRadioButton("女");
    private final JTextField phoneField = new JTextField(16);
    private final JComboBox<String> typeBox = new JComboBox<>();
    private final JTextField expireField = new JTextField(16);
    private final JTextField remarkField = new JTextField(16);
    private final MemberDAO memberDAO;
    private final Member member;
    private final MemberPanel panel;

    public MemberEditDialog(JFrame parent, MemberDAO memberDAO, Member member, MemberPanel panel) {
        super(parent, "修改会员", true);
        this.memberDAO = memberDAO;
        this.member = member;
        this.panel = panel;
        buildUI();
        fillData();
        setSize(380, 360);
        setLocationRelativeTo(parent);
    }

    private void buildUI() {
        JPanel form = new JPanel(new GridLayout(6, 2, 10, 10));
        CardTypeCatalog.names().forEach(typeBox::addItem);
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

    private void fillData() {
        nameField.setText(member.getName());
        if ("女".equals(member.getGender())) {
            femaleBtn.setSelected(true);
        } else {
            maleBtn.setSelected(true);
        }
        phoneField.setText(member.getPhone());
        typeBox.setSelectedItem(member.getType());
        expireField.setText(member.getExpireTime());
        remarkField.setText(member.getRemark() == null ? "" : member.getRemark());
    }

    private void doSave() {
        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();
        if (name.isEmpty() || phone.isEmpty()) {
            MsgUtil.warn((JFrame) getOwner(), "姓名和手机号不能为空！");
            return;
        }
        Member exist = memberDAO.getByPhone(phone);
        if (exist != null && exist.getId() != member.getId()) {
            MsgUtil.warn((JFrame) getOwner(), "该手机号已被其他会员使用！");
            return;
        }
        member.setName(name);
        member.setGender(maleBtn.isSelected() ? "男" : "女");
        member.setPhone(phone);
        member.setType((String) typeBox.getSelectedItem());
        member.setExpireTime(expireField.getText().trim());
        member.setRemark(remarkField.getText().trim());
        memberDAO.update(member);
        MsgUtil.info((JFrame) getOwner(), "修改成功！");
        dispose();
        panel.reload();
    }
}
