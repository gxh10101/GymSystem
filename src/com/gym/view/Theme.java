package com.gym.view;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.UIManager;
import javax.swing.plaf.metal.MetalLookAndFeel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import javax.swing.JLabel;

/**
 * 统一视觉主题：配色与参考站点一致（蓝紫主色 + 薄荷渐变、白色卡片、浅灰蓝背景）。
 */
public final class Theme {

    /** 页面背景 */
    public static final Color BG = new Color(0xE9, 0xEB, 0xF2);
    /** 卡片白 */
    public static final Color CARD = Color.WHITE;
    /** 主色（按钮 / 价格 / 强调） */
    public static final Color PRIMARY = new Color(0x6B, 0x7B, 0xF7);
    /** 主色按下态 */
    public static final Color PRIMARY_DARK = new Color(0x56, 0x68, 0xE8);
    /** 正文文字 */
    public static final Color TEXT = new Color(0x1F, 0x23, 0x33);
    /** 次要 / 原价灰 */
    public static final Color SUB = new Color(0xB4, 0xB7, 0xC3);
    /** 浅紫底（菜单 / 图标圈） */
    public static final Color LIGHT = new Color(0xEE, 0xF0, 0xFB);
    /** 横幅渐变薄荷色 */
    public static final Color MINT = new Color(0xA8, 0xE6, 0xCF);

    private Theme() {
    }

    /** 初始化全局外观与默认色，应在创建窗口前调用。 */
    public static void init() {
        try {
            UIManager.setLookAndFeel(new MetalLookAndFeel());
        } catch (Exception ignored) {
        }
        UIManager.put("Panel.background", BG);
        UIManager.put("Panel.foreground", TEXT);
        UIManager.put("Label.foreground", TEXT);
        UIManager.put("Button.background", PRIMARY);
        UIManager.put("Button.foreground", Color.WHITE);
        UIManager.put("Button.select", PRIMARY_DARK);
        UIManager.put("TextField.background", CARD);
        UIManager.put("ComboBox.background", CARD);
        UIManager.put("Table.background", CARD);
        UIManager.put("Table.gridColor", new Color(0xE5, 0xE8, 0xF2));
        UIManager.put("ScrollPane.background", BG);
        UIManager.put("OptionPane.background", CARD);
    }

    /** 主操作按钮：蓝紫底、白字、扁平圆角观感。 */
    public static void primary(JButton b) {
        b.setBackground(PRIMARY);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        b.setBorder(BorderFactory.createEmptyBorder(8, 18, 8, 18));
    }

    /** 次要按钮：浅紫底、主色文字。 */
    public static void secondary(JButton b) {
        b.setBackground(LIGHT);
        b.setForeground(PRIMARY_DARK);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        b.setBorder(BorderFactory.createEmptyBorder(8, 18, 8, 18));
    }

    /** 左侧菜单按钮：浅紫底、主色文字。 */
    public static void menu(JButton b) {        b.setBackground(LIGHT);
        b.setForeground(PRIMARY_DARK);
        b.setFocusPainted(false);
        b.setFont(new Font("微软雅黑", Font.PLAIN, 15));
        b.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0xDD, 0xE1, 0xF5), 1, true),
                BorderFactory.createEmptyBorder(12, 10, 12, 10)));
    }

    /** 白色卡片容器。 */
    public static void card(JComponent c) {
        c.setBackground(CARD);
        c.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
    }

    /** 顶部蓝紫→薄荷渐变横幅。 */
    public static JPanel banner(String title, String sub) {
        JPanel p = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setPaint(new GradientPaint(0, 0, PRIMARY, getWidth(), 0, MINT));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        JPanel inner = new JPanel(new GridBagLayout());
        inner.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel titleLabel = new JLabel(title, JLabel.CENTER);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 22));
        JLabel subLabel = new JLabel(sub, JLabel.CENTER);
        subLabel.setForeground(Color.WHITE);
        subLabel.setFont(new Font("微软雅黑", Font.PLAIN, 12));
        gbc.anchor = GridBagConstraints.CENTER;
        inner.add(titleLabel, gbc);
        gbc.gridy = 1;
        gbc.insets = new java.awt.Insets(6, 0, 0, 0);
        inner.add(subLabel, gbc);
        p.add(inner, BorderLayout.CENTER);
        return p;
    }
}
