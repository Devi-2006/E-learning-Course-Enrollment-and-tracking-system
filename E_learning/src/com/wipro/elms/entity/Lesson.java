package com.wipro.elms.entity;

public class Lesson {
private String lessonId;
private String courseId;
private String topic;
private int durationMinutes;
public Lesson(String lessonId, String courseId, String topic, int durationMinutes) {
    this.lessonId = lessonId;
    this.courseId = courseId;
    this.topic = topic;
    this.durationMinutes = durationMinutes;
}

public String getLessonId() {
	return lessonId;
}
public void setLessonId(String lessonId) {
	this.lessonId = lessonId;
}
public String getCourseId() {
	return courseId;
}
public void setCourseId(String courseId) {
	this.courseId = courseId;
}
public String getTopic() {
	return topic;
}
public void setTopic(String topic) {
	this.topic = topic;
}
public int getDurationMinutes() {
	return durationMinutes;
}
public void setDurationMinutes(int durationMinutes) {
	this.durationMinutes = durationMinutes;
}
@Override
public String toString() {
	return "Lesson [lessonId=" + lessonId + ", courseId=" + courseId + ", topic=" + topic + ", durationMinutes="
			+ durationMinutes + "]";
}

}
