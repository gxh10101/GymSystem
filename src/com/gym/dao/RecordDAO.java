package com.gym.dao;

import com.gym.entity.Record;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * 收费记录 DAO：按会员姓名 + 日期区间分页查询（MySQL 持久化）。
 */
public class RecordDAO {

    private Record mapRecord(ResultSet rs) throws Exception {
        return new Record(
                rs.getInt("id"),
                rs.getString("member_name"),
                rs.getString("phone"),
                rs.getString("card_type"),
                rs.getDouble("money"),
                rs.getString("pay_time"),
                rs.getString("operator"));
    }

    public void addRecord(String memberName, String phone, String cardType,
                          double money, String payTime, String operator) {
        String sql = "INSERT INTO record (member_name, phone, card_type, money, pay_time, operator) " +
                "VALUES (?, ?, ?, ?, ?, ?)";
        Connection conn = DBUtil.getConnection();
        if (conn == null) return;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, memberName);
            ps.setString(2, phone);
            ps.setString(3, cardType);
            ps.setDouble(4, money);
            ps.setString(5, payTime);
            ps.setString(6, operator);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, null);
        }
    }

    /** 删除指定会员的所有收费记录（会员删除时级联同步）。 */
    public void removeByMemberName(String memberName) {
        String sql = "DELETE FROM record WHERE member_name=?";
        Connection conn = DBUtil.getConnection();
        if (conn == null) return;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, memberName);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, null);
        }
    }

    private List<Record> listAll() {
        List<Record> list = new ArrayList<>();
        String sql = "SELECT * FROM record ORDER BY id";
        Connection conn = DBUtil.getConnection();
        if (conn == null) return list;
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapRecord(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, null);
        }
        return list;
    }

    private List<Record> filter(String name, String sDate, String eDate) {
        List<Record> result = new ArrayList<>();
        String kw = name == null ? "" : name.trim();
        for (Record r : listAll()) {
            String date = r.getPayTime() == null ? "" : r.getPayTime().substring(0, Math.min(10, r.getPayTime().length()));
            boolean matchName = kw.isEmpty() || r.getMemberName().contains(kw);
            boolean matchStart = sDate == null || sDate.trim().isEmpty() || date.compareTo(sDate.trim()) >= 0;
            boolean matchEnd = eDate == null || eDate.trim().isEmpty() || date.compareTo(eDate.trim()) <= 0;
            if (matchName && matchStart && matchEnd) {
                result.add(r);
            }
        }
        return result;
    }

    public int count(String name, String sDate, String eDate) {
        return filter(name, sDate, eDate).size();
    }

    public List<Record> searchRecord(String name, String sDate, String eDate, int pageNum, int pageSize) {
        List<Record> all = filter(name, sDate, eDate);
        int from = Math.max(0, (pageNum - 1) * pageSize);
        int to = Math.min(all.size(), from + pageSize);
        if (from >= all.size()) {
            return new ArrayList<>();
        }
        return new ArrayList<>(all.subList(from, to));
    }
}
