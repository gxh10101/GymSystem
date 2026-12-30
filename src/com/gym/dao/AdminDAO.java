package com.gym.dao;

import com.gym.entity.Admin;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * 管理员 DAO：登录校验（MySQL 持久化）。
 */
public class AdminDAO {

    /**
     * 登录校验，成功返回管理员对象（不含密码），失败返回 null。
     */
    public Admin login(String username, String password) {
        if (username == null || password == null) {
            return null;
        }
        String sql = "SELECT id, username, name FROM admin WHERE username = ? AND password = ?";
        Connection conn = DBUtil.getConnection();
        if (conn == null) {
            return null;
        }
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username.trim());
            ps.setString(2, password.trim());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Admin admin = new Admin(
                        rs.getInt("id"),
                        rs.getString("username"),
                        "",
                        rs.getString("name"));
                DBUtil.close(conn, ps, rs);
                return admin;
            }
            DBUtil.close(conn, ps, rs);
        } catch (Exception e) {
            e.printStackTrace();
            DBUtil.close(conn, null);
        }
        return null;
    }
}
