package com.gym.view;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

/**
 * 消息提示工具类：统一封装弹窗、提示与确认框。
 */
public class MsgUtil {

    private MsgUtil() {
    }

    public static void info(JFrame parent, String msg) {
        JOptionPane.showMessageDialog(parent, msg, "提示", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void error(JFrame parent, String msg) {
        JOptionPane.showMessageDialog(parent, msg, "错误", JOptionPane.ERROR_MESSAGE);
    }

    public static void warn(JFrame parent, String msg) {
        JOptionPane.showMessageDialog(parent, msg, "警告", JOptionPane.WARNING_MESSAGE);
    }

    /**
     * 确认对话框，返回用户是否点击“确定”。
     */
    public static boolean confirm(JFrame parent, String msg) {
        int r = JOptionPane.showConfirmDialog(parent, msg, "确认",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        return r == JOptionPane.YES_OPTION;
    }
}
