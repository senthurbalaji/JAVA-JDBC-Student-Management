package com.course.service;

import java.sql.Connection;
import java.sql.Date;

import com.course.bean.Course;
import com.course.bean.Enrollment;
import com.course.dao.CourseDAO;
import com.course.dao.EnrollmentDAO;
import com.course.util.ActiveEnrollmentException;
import com.course.util.CourseFullException;
import com.course.util.DBUtil;
import com.course.util.ValidationException;

public class EnrollmentService {

	CourseDAO courseDAO = new CourseDAO();
	EnrollmentDAO enrollmentDAO = new EnrollmentDAO();

	public boolean enrollStudent(String courseID, String studentID, String studentName, double amountPaid,
			Date enrollmentDate) throws Exception {

		if (courseID == null || studentID == null || studentName == null || amountPaid <= 0) {
			throw new ValidationException();
		}

		Course course = courseDAO.findCourse(courseID);

		if (course.getCourseID() == null) {
			throw new ValidationException();
		}

		if (course.getAvailableSeats() <= 0) {
			throw new CourseFullException();
		}

		Enrollment e = new Enrollment();
		e.setEnrollmentID(enrollmentDAO.generateEnrollmentID());
		e.setCourseID(courseID);
		e.setStudentID(studentID);
		e.setStudentName(studentName);
		e.setAmountPaid(amountPaid);
		e.setEnrollmentDate(enrollmentDate);
		e.setStatus("ACTIVE");

		Connection con = DBUtil.getConnection();

		try {
			boolean inserted = enrollmentDAO.recordEnrollment(e);

			if (!inserted) {
				con.rollback();
				return false;
			}

			courseDAO.updateAvailableSeats(courseID, course.getAvailableSeats() - 1);

			con.commit();
			con.close();
			return true;

		} catch (Exception ex) {
			con.rollback();
			con.close();
			throw ex;
		}
	}

	public boolean cancelEnrollment(int enrollmentID, boolean refund) throws Exception {

		Connection con = DBUtil.getConnection();

		try {
			boolean result = enrollmentDAO.cancelEnrollment(enrollmentID);

			if (!result) {
				con.rollback();
				return false;
			}

			if (refund) {
				System.out.println("Refund initiated...");
			}

			con.commit();
			con.close();
			return true;

		} catch (Exception ex) {
			con.rollback();
			con.close();
			throw ex;
		}
	}
}
