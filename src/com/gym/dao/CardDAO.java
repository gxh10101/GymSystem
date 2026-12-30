package com.gym.dao;

import com.gym.entity.Card;
import com.gym.entity.Member;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * 会员卡 DAO：办卡、卡列表；办卡成功后自动生成一条收费记录（MySQL 持久化）。
 */
public class CardDAO {

    private final MemberDAO memberDAO = new MemberDAO();
    private final RecordDAO recordDAO = new RecordDAO();

    private Card mapCard(ResultSet rs) throws Exception {
        return new Card(
                rs.getInt("id"),
                rs.getInt("member_id"),
                rs.getString("member_name"),
                rs.getString("card_type"),
                rs.getDouble("money"),
                rs.getString("expire_time"),
                rs.getString("create_time"));
    }

    public List<Card> listAll() {
        List<Card> list = new ArrayList<>();
        String sql = "SELECT * FROM card ORDER BY id";
        Connection conn = DBUtil.getConnection();
        if (conn == null) return list;
        try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapCard(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, null);
        }
        return list;
    }

    /** 删除指定会员的所有会员卡（会员删除时级联同步）。 */
    public void removeByMemberId(int memberId) {
        String sql = "DELETE FROM card WHERE member_id=?";
        Connection conn = DBUtil.getConnection();
        if (conn == null) return;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, memberId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, null);
        }
    }

    /**
     * 为指定会员办卡。
     *
     * @param memberId 会员编号
     * @param cardType 卡种（年卡/季卡/双月卡/月卡/15天卡/周卡/1天卡/新人体验卡）
     * @param money    收费金额
     * @param expire   到期日期 yyyy-MM-dd
     * @return 是否成功
     */
    public boolean addCard(int memberId, String cardType, double money, String expire) {
        Member member = null;
        for (Member m : memberDAO.listAll()) {
            if (m.getId() == memberId) {
                member = m;
                break;
            }
        }
        if (member == null) {
            return false;
        }
        String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String sql = "INSERT INTO card (member_id, member_name, card_type, money, expire_time, create_time) " +
                "VALUES (?, ?, ?, ?, ?, ?)";
        Connection conn = DBUtil.getConnection();
        if (conn == null) return false;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, memberId);
            ps.setString(2, member.getName());
            ps.setString(3, cardType);
            ps.setDouble(4, money);
            ps.setString(5, expire);
            ps.setString(6, now);
            ps.executeUpdate();

            // 同步更新会员类型与到期时间
            member.setType(cardType);
            member.setExpireTime(expire);
            memberDAO.update(member);

            // 生成收费记录
            recordDAO.addRecord(member.getName(), member.getPhone(), cardType, money, now, "管理员");
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.close(conn, null);
        }
    }

    /**
     * 根据卡种期限推算到期日期（可在界面上手工修改）。
     */
    public static String defaultExpire(String cardType) {
        LocalDate today = LocalDate.now();
        return today.plusDays(CardTypeCatalog.daysOf(cardType)).toString();
    }
}
