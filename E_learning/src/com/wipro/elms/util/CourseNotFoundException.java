package com.wipro.elms.util;
public class CourseNotFoundException extends Exception {
	public CourseNotFoundException(String courseId) {
		super("Course with ID: " + courseId + " not found");
	}
}
