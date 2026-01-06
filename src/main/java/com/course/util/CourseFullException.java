package com.course.util;

public class CourseFullException extends Exception {
	public String toString() {
		return "Course is full or no seats available";
	}
}