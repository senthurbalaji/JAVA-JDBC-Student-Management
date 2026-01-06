package com.course.dao;

import com.course.bean.Enrollment;
import com.course.util.DBUtil;
import java.sql.*;

public class EnrollmentDAO {
	public int generateEnrollmentID() throws Exception {
		Connection con = DBUtil.getConnection();
		PreparedStatement ps = con.prepareStatement("SELECT MAX(ENROLLMENT_ID)+1 FROM ENROLLMENT_TBL");
		ResultSet rs = ps.executeQuery();
		rs.next();
		return rs.getInt(1);
	}

	public boolean recordEnrollment(Enrollment e) throws Exception {
		Connection con = DBUtil.getConnection();
		PreparedStatement ps = con.prepareStatement("INSERT INTO ENROLLMENT_TBL VALUES(?,?,?,?,?,?,?)");
		ps.setInt(1, e.getEnrollmentID());
		ps.setString(2, e.getCourseID());
		ps.setString(3, e.getStudentID());
		ps.setString(4, e.getStudentName());
		ps.setDouble(5, e.getAmountPaid());
		ps.setDate(6, new java.sql.Date(e.getEnrollmentDate().getTime()));
		ps.setString(7, e.getStatus());
		return ps.executeUpdate() > 0;
	}

	public boolean cancelEnrollment(int id) throws Exception {
		Connection con = DBUtil.getConnection();
		PreparedStatement ps = con
				.prepareStatement("UPDATE ENROLLMENT_TBL SET STATUS='CANCELLED' WHERE ENROLLMENT_ID=?");
		ps.setInt(1, id);
		boolean result = ps.executeUpdate() > 0;
		con.commit();
		con.close();
		return result;
	}
}