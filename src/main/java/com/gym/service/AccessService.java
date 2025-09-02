package com.gym.service;


import com.gym.dao.MemberDao;
import com.gym.dao.MembershipDao;
import com.gym.model.Member;
import com.gym.model.Membership;


import java.time.LocalDate;
import java.time.temporal.ChronoUnit;


public class AccessService {
private final MemberDao memberDao = new MemberDao();
private final MembershipDao membershipDao = new MembershipDao();
private final int GRACE_DAYS = 7; // فترة الزالقة


public String handleRfidScan(String rfid) {
Member member = memberDao.findByRfid(rfid);
if (member == null) return "بطاقة غير معروفة";


Membership m = membershipDao.getLatestForMember(member.getId());
if (m == null) return "لا يوجد اشتراك";
if (!m.isActive()) return "الاشتراك غير مفعل";


LocalDate today = LocalDate.now();
LocalDate end = m.getEndDate();


if (!today.isAfter(end)) {
return "مسموح بالدخول — اشتراك ساري حتى: " + end.toString();
} else {
long daysAfter = ChronoUnit.DAYS.between(end, today);
if (daysAfter <= GRACE_DAYS) {
return "انتهى الاشتراك منذ " + daysAfter + " يوم — ضمن فترة السماح ("+GRACE_DAYS+" يوم). الدخول مسموح مؤقتاً.";
} else {
return "انتهى الاشتراك منذ " + daysAfter + " يوم — الدخول مرفوض. الرجاء التجديد.";
}
}
}
}