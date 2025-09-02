package com.gym.dao;


import com.gym.model.Membership;
import com.gym.util.DbUtil;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;


public class MembershipDao {
public Membership getLatestForMember(int memberId) {
String sql = "SELECT * FROM memberships WHERE member_id = ? ORDER BY end_date DESC LIMIT 1";
try (Connection c = DbUtil.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
ps.setInt(1, memberId);
ResultSet rs = ps.executeQuery();
if (rs.next()) {
Membership m = new Membership();
m.setId(rs.getInt("id"));
m.setMemberId(rs.getInt("member_id"));
m.setStartDate(LocalDate.parse(rs.getString("start_date")));
m.setEndDate(LocalDate.parse(rs.getString("end_date")));
m.setActive(rs.getInt("active") == 1);
return m;
}
} catch (Exception e) {
e.printStackTrace();
}
return null;
}
}