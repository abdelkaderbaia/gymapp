package com.gym.dao;

import com.gym.model.Member;
import com.gym.util.DbUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MemberDao {
    public Member findByRfid(String rfid) {
        try (Connection c = DbUtil.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM members WHERE rfid_code = ?")) {
            ps.setString(1, rfid);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Member m = new Member();
                m.setId(rs.getInt("id"));
                m.setFirstName(rs.getString("first_name"));
                m.setLastName(rs.getString("last_name"));
                m.setRfidCode(rs.getString("rfid_code"));
                return m;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}