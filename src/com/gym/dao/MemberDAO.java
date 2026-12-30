package com.gym.dao;

import com.gym.entity.Member;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * 会员 DAO：查询（关键字 + 类型 + 分页）、新增、修改、删除、按手机号查重（MySQL 持久化）。
 */
public class MemberDAO {

    private Member mapMember(ResultSet rs) throws Exception {
        return new Member(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("gender"),
                rs.getString("phone"),
                rs.getString("join_time"),
                rs.getString("type"),
                rs.getString("expire_time"),
                rs.getString("remark"));
    }

    /** 查询全部会员（按编号排序）。 */
    public List<Member> listAll() {
        List<Member> list = new ArrayList<>();
        String sql = "SELECT * FROM member ORDER BY id";
        Connection conn = DBUtil.getConnection();
        if (conn == null) return list;
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapMember(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, null);
        }
        return list;
    }

    private List<Member> filter(String keyword, String type) {
        List<Member> result = new ArrayList<>();
        String kw = keyword == null ? "" : keyword.trim();
        String tp = type == null ? "全部" : type.trim();
        for (Member m : listAll()) {
            boolean matchKw = kw.isEmpty()
                    || m.getName().contains(kw)
                    || (m.getPhone() != null && m.getPhone().contains(kw));
            boolean matchType = "全部".equals(tp) || tp.equals(m.getType());
            if (matchKw && matchType) {
                result.add(m);
            }
        }
        return result;
    }

    public int count(String keyword, String type) {
        return filter(keyword, type).size();
    }

    /** 分页查询。 */
    public List<Member> search(String keyword, String type, int pageNum, int pageSize) {
        List<Member> all = filter(keyword, type);
        int from = Math.max(0, (pageNum - 1) * pageSize);
        int to = Math.min(all.size(), from + pageSize);
        if (from >= all.size()) {
            return new ArrayList<>();
        }
        return new ArrayList<>(all.subList(from, to));
    }

    public Member getByPhone(String phone) {
        if (phone == null) return null;
        String sql = "SELECT * FROM member WHERE phone = ?";
        Connection conn = DBUtil.getConnection();
        if (conn == null) return null;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, phone.trim());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Member m = mapMember(rs);
                DBUtil.close(conn, ps, rs);
                return m;
            }
            DBUtil.close(conn, ps, rs);
        } catch (Exception e) {
            e.printStackTrace();
            DBUtil.close(conn, null);
        }
        return null;
    }

    public boolean add(Member member) {
        String sql = "INSERT INTO member (name, gender, phone, join_time, type, expire_time, remark) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";
        Connection conn = DBUtil.getConnection();
        if (conn == null) return false;
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, member.getName());
            ps.setString(2, member.getGender());
            ps.setString(3, member.getPhone());
            ps.setString(4, member.getJoinTime());
            ps.setString(5, member.getType());
            ps.setString(6, member.getExpireTime());
            ps.setString(7, member.getRemark());
            ps.executeUpdate();
            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) {
                member.setId(keys.getInt(1));
            }
            DBUtil.close(conn, ps, keys);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            DBUtil.close(conn, null);
            return false;
        }
    }

    public boolean update(Member member) {
        String sql = "UPDATE member SET name=?, gender=?, phone=?, type=?, expire_time=?, remark=? WHERE id=?";
        Connection conn = DBUtil.getConnection();
        if (conn == null) return false;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, member.getName());
            ps.setString(2, member.getGender());
            ps.setString(3, member.getPhone());
            ps.setString(4, member.getType());
            ps.setString(5, member.getExpireTime());
            ps.setString(6, member.getRemark());
            ps.setInt(7, member.getId());
            int rows = ps.executeUpdate();
            DBUtil.close(conn, ps);
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            DBUtil.close(conn, null);
            return false;
        }
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM member WHERE id=?";
        Connection conn = DBUtil.getConnection();
        if (conn == null) return false;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            DBUtil.close(conn, ps);
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            DBUtil.close(conn, null);
            return false;
        }
    }
}
