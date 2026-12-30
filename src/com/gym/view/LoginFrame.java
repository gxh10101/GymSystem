package com.gym.view;

import com.gym.dao.AdminDAO;
import com.gym.dao.DBUtil;
import com.gym.entity.Admin;

import java.sql.Connection;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

/**
 * 登录窗口：管理员账号密码校验，成功后进入主界面。
 */
public class LoginFrame extends JFrame {

    private final JTextField usernameField = new JTextField(16);
    private final JPasswordField passwordField = new JPasswordField(16);
    private final AdminDAO adminDAO = new AdminDAO();

    public LoginFrame() {
        setTitle("健身房会员管理系统 - 登录");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(440, 380);
        setLocationRelativeTo(null);
        buildUI();
    }

    private void buildUI() {
        add(Theme.banner("健身房会员管理系统", "24小时自助健身 · 无推销"), BorderLayout.NORTH);

        JPanel center = new JPanel(new GridBagLayout());
        center.setBackground(Theme.BG);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(18, 10, 10, 10);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.EAST;
        center.add(new JLabel("用户名："), gbc);
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        center.add(usernameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.EAST;
        center.add(new JLabel("密　码："), gbc);
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        center.add(passwordField, gbc);

        JPanel btnPanel = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 20, 0));
        btnPanel.setBackground(Theme.BG);
        JButton loginBtn = new JButton("登录");
        JButton resetBtn = new JButton("重置");
        Theme.primary(loginBtn);
        Theme.secondary(resetBtn);
        btnPanel.add(loginBtn);
        btnPanel.add(resetBtn);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(20, 10, 10, 10);
        center.add(btnPanel, gbc);

        add(center, BorderLayout.CENTER);

        loginBtn.addActionListener(e -> doLogin());
        resetBtn.addActionListener(e -> {
            usernameField.setText("");
            passwordField.setText("");
        });
        passwordField.addActionListener(e -> doLogin());
    }

    private void doLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        // 先判断数据库是否可达，避免连接失败时也误报“密码错误”
        Connection conn = DBUtil.getConnection();
        if (conn == null) {
            MsgUtil.error(this, "数据库连接失败：请先启动本地 MySQL（3307）实例，再登录！");
            return;
        }
        DBUtil.close(conn, null);
        Admin admin = adminDAO.login(username, password);
        if (admin == null) {
            MsgUtil.error(this, "用户名或密码错误！");
            return;
        }
        MsgUtil.info(this, "欢迎，" + admin.getName() + "！");
        dispose();
        MainFrame mainFrame = new MainFrame(admin);
        mainFrame.setVisible(true);
    }

    public static void main(String[] args) {
        Theme.init();
        java.awt.EventQueue.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
