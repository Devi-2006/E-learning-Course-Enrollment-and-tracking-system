package com.wipro.elms.entity;

public class Course {
	private String courseId;
	private String title;
	private String category;
	public Course(String courseId, String title, String category) {
	    this.courseId = courseId;
	    this.title = title;
	    this.category = category;
	}

	public String getCourseId() {
		return courseId;
	}
	public void setCourseId(String courseId) {
		this.courseId = courseId;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	@Override
	public String toString() {
		return "Course [courseId=" + courseId + ", title=" + title + ", category=" + category + "]";
	}
	
}
