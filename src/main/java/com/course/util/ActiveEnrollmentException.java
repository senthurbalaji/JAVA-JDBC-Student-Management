package com.course.util;

public class ActiveEnrollmentException extends Exception {
	public String toString() {
		return "Course has active enrollments and cannot be removed";
	}
}