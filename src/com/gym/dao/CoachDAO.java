package com.gym.dao;

import com.gym.entity.Booking;
import com.gym.entity.Coach;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 私教 DAO：教练墙与预约记录（MySQL 持久化）。
 */
public class CoachDAO {

    public static final List<String> SLOTS = Arrays.asList(
            "09:00-10:00", "10:30-11:30", "14:00-15:00",
            "16:00-17:00", "19:00-20:00", "20:00-21:00"
    );

    public List<Coach> listCoaches() {
        List<Coach> list = new ArrayList<>();
        String sql = "SELECT * FROM coach ORDER BY id";
        Connection conn = DBUtil.getConnection();
        if (conn == null) return list;
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Coach(rs.getString("name"), rs.getString("emoji"), rs.getString("specialty")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, null);
        }
        return list;
    }

    public List<Booking> listBookings() {
        List<Booking> list = new ArrayList<>();
        String sql = "SELECT * FROM booking ORDER BY id";
        Connection conn = DBUtil.getConnection();
        if (conn == null) return list;
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Booking(
                        rs.getString("coach_name"),
                        rs.getString("emoji"),
                        rs.getString("specialty"),
                        rs.getString("date"),
                        rs.getString("slot")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, null);
        }
        return list;
    }

    public void addBooking(Coach coach, String date, String slot) {
        String sql = "INSERT INTO booking (coach_name, emoji, specialty, date, slot) VALUES (?, ?, ?, ?, ?)";
        Connection conn = DBUtil.getConnection();
        if (conn == null) return;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, coach.getName());
            ps.setString(2, coach.getEmoji());
            ps.setString(3, coach.getSpecialty());
            ps.setString(4, date);
            ps.setString(5, slot);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, null);
        }
    }
}
