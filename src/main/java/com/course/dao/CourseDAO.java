package com.course.dao;

import com.course.bean.Course;
import com.course.util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseDAO {
	public Course findCourse(String courseID) throws Exception {
		Connection con = DBUtil.getConnection();
		PreparedStatement ps = con.prepareStatement("SELECT * FROM COURSE_TBL WHERE COURSE_ID=?");
		ps.setString(1, courseID);
		ResultSet rs = ps.executeQuery();
		Course c = new Course();
		if (rs.next()) {
			c.setCourseID(rs.getString(1));
			c.setTitle(rs.getString(2));
			c.setPrice(rs.getDouble(3));
			c.setTotalSeats(rs.getInt(4));
			c.setAvailableSeats(rs.getInt(5));
			c.setStartDate(rs.getDate(6));
		}
		return c;
	}

	public boolean insertCourse(Course c) throws Exception {
		Connection con = DBUtil.getConnection();
		PreparedStatement ps = con.prepareStatement("INSERT INTO COURSE_TBL VALUES(?,?,?,?,?,?)");
		ps.setString(1, c.getCourseID());
		ps.setString(2, c.getTitle());
		ps.setDouble(3, c.getPrice());
		ps.setInt(4, c.getTotalSeats());
		ps.setInt(5, c.getAvailableSeats());
		ps.setDate(6, c.getStartDate());
		int rows = ps.executeUpdate();
		if (rows > 0) {
			con.commit();
			con.close();
			return true;
		}
		con.close();
		return false;
	}

	public boolean updateAvailableSeats(String courseID, int seats) throws Exception {
		Connection con = DBUtil.getConnection();
		PreparedStatement ps = con.prepareStatement("UPDATE COURSE_TBL SET AVAILABLE_SEATS=? WHERE COURSE_ID=?");
		ps.setInt(1, seats);
		ps.setString(2, courseID);
		int rows = ps.executeUpdate();
		if (rows > 0) {
			con.commit();
			con.close();
			return true;
		}
		con.close();
		return false;
	}

	public boolean deleteCourse(String courseID) throws Exception {
		Connection con = DBUtil.getConnection();
		PreparedStatement ps = con.prepareStatement("DELETE FROM COURSE_TBL WHERE COURSE_ID=?");
		ps.setString(1, courseID);
		int rows = ps.executeUpdate();
		if (rows > 0) {
			con.commit();
			con.close();
			return true;
		}
		con.close();
		return false;
	}

	public List<Course> viewAllCourses() throws Exception {
		List<Course> list = new ArrayList<>();
		Connection con = DBUtil.getConnection();
		PreparedStatement ps = con.prepareStatement("SELECT * FROM COURSE_TBL");
		ResultSet rs = ps.executeQuery();
		while (rs.next()) {
			Course c = new Course();
			c.setCourseID(rs.getString(1));
			c.setTitle(rs.getString(2));
			c.setPrice(rs.getDouble(3));
			c.setTotalSeats(rs.getInt(4));
			c.setAvailableSeats(rs.getInt(5));
			c.setStartDate(rs.getDate(6));
			list.add(c);
		}
		con.close();
		return list;
	}
}