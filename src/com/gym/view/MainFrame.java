package com.gym.view;

import com.gym.entity.Admin;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;

/**
 * 主窗口：左侧功能菜单，右侧内容区（会员管理 / 办卡管理 / 收费记录 / 私教预约）。
 */
public class MainFrame extends JFrame {

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel centerPanel = new JPanel(cardLayout);
    private final Admin admin;

    public MainFrame(Admin admin) {
        this.admin = admin;
        setTitle("健身房会员管理系统");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 720);
        setLocationRelativeTo(null);
        buildUI();
    }

    private void buildUI() {
        // 顶部渐变横幅
        JPanel top = Theme.banner("健身房会员管理系统", "24小时自助健身 · 无推销");
        JLabel welcome = new JLabel("操作员：" + admin.getName());
        welcome.setForeground(Color.WHITE);
        welcome.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 20, 0, 20));
        top.add(welcome, BorderLayout.EAST);

        // 左侧菜单
        JPanel menu = new JPanel(new GridLayout(4, 1, 10, 10));
        menu.setBackground(Theme.BG);
        menu.setPreferredSize(new Dimension(170, getHeight()));
        menu.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 16, 20, 16));
        JButton memberBtn = new JButton("会员管理");
        JButton cardBtn = new JButton("办卡管理");
        JButton recordBtn = new JButton("收费记录");
        JButton coachBtn = new JButton("私教预约");
        Theme.menu(memberBtn);
        Theme.menu(cardBtn);
        Theme.menu(recordBtn);
        Theme.menu(coachBtn);
        menu.add(memberBtn);
        menu.add(cardBtn);
        menu.add(recordBtn);
        menu.add(coachBtn);

        // 右侧内容
        centerPanel.setBackground(Theme.BG);
        MemberPanel memberPanel = new MemberPanel();
        CardPanel cardPanel = new CardPanel();
        RecordPanel recordPanel = new RecordPanel();
        CoachPanel coachPanel = new CoachPanel();
        centerPanel.add(memberPanel, "member");
        centerPanel.add(cardPanel, "card");
        centerPanel.add(recordPanel, "record");
        centerPanel.add(coachPanel, "coach");

        memberBtn.addActionListener(e -> { memberPanel.reload(); cardLayout.show(centerPanel, "member"); });
        cardBtn.addActionListener(e -> { cardPanel.refresh(); cardLayout.show(centerPanel, "card"); });
        recordBtn.addActionListener(e -> { recordPanel.refresh(); cardLayout.show(centerPanel, "record"); });
        coachBtn.addActionListener(e -> { coachPanel.refresh(); cardLayout.show(centerPanel, "coach"); });

        add(top, BorderLayout.NORTH);
        add(menu, BorderLayout.WEST);
        add(centerPanel, BorderLayout.CENTER);
    }
}
