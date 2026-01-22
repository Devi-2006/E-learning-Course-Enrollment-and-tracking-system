package com.wipro.elms.entity;

public class Enrollments {
	private String enrollmentId;
	private String studentId;
	private String courseId;
	private int completedLessons;
	private int totalLessons;
	private double progressPercentage;
	public Enrollments(String enrollmentId, String studentId, String courseId, int completedLessons, int totalLessons, double progressPercentage) {
	    this.enrollmentId = enrollmentId;
	    this.studentId = studentId;
	    this.courseId = courseId;
	    this.completedLessons = completedLessons;
	    this.totalLessons = totalLessons;
	    this.progressPercentage = progressPercentage;
	}

	public String getEnrollmentId() {
		return enrollmentId;
	}
	public void setEnrollmentId(String enrollmentId) {
		this.enrollmentId = enrollmentId;
	}
	public String getStudentId() {
		return studentId;
	}
	public void setStudentId(String studentId) {
		this.studentId = studentId;
	}
	public String getCourseId() {
		return courseId;
	}
	public void setCourseId(String courseId) {
		this.courseId = courseId;
	}
	public int getCompletedLessons() {
		return completedLessons;
	}
	public void setCompletedLessons(int completedLessons) {
		this.completedLessons = completedLessons;
	}
	public int getTotalLessons() {
		return totalLessons;
	}
	public void setTotalLessons(int totalLessons) {
		this.totalLessons = totalLessons;
	}
	public double getProgressPercentage() {
		return progressPercentage;
	}
	public void setProgressPercentage(double progressPercentage) {
		this.progressPercentage = progressPercentage;
	}
	@Override
	public String toString() {
		return "Enrollments [enrollmentId=" + enrollmentId + ", studentId=" + studentId + ", courseId=" + courseId
				+ ", completedLessons=" + completedLessons + ", totalLessons=" + totalLessons + ", progressPercentage="
				+ progressPercentage + "]";
	}
	
}
