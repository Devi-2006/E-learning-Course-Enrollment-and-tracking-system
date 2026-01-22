package com.wipro.elms.service;
import java.util.ArrayList;
import com.wipro.elms.util.StudentNotFoundException;
import com.wipro.elms.util.CourseNotFoundException;
import com.wipro.elms.util.InvalidEnrollmentException;

import com.wipro.elms.entity.Student;
import com.wipro.elms.entity.Course;
import com.wipro.elms.entity.Lesson;
import com.wipro.elms.entity.Enrollments;

public class CourseService {
	private ArrayList <Student>students;
	private ArrayList <Course>courses;
	private ArrayList <Lesson>lessons;
	private ArrayList <Enrollments>enrollments;

	public CourseService(ArrayList<Student>students,
			ArrayList<Course>courses,
			ArrayList<Lesson>lessons,
			ArrayList<Enrollments>enrollments) {
		this.students=students;
		this.courses=courses;
		this.lessons=lessons;
		this.enrollments=enrollments;
	}
	public void addStudent(Student s) {
		for(Student existingstudent:students) {
			if(existingstudent.getStudentId().equals(s.getStudentId())) {
				throw new IllegalArgumentException("Student Id already found:"+s.getStudentId());
			}
		}
		students.add(s);
		System.out.println("Student added successfully: " + s.getStudentId());

	}
	public Student findStudent(String studentId) throws StudentNotFoundException {
		for(Student x:students) {
			if(x.getStudentId().equals(studentId)) {
				return x;
			}
		}
		throw new StudentNotFoundException(studentId);
	}
	public void addCourse(Course c) {
		for(Course x:courses) {
			if(x.getCourseId().equals(c.getCourseId())) {
				throw new IllegalArgumentException("Course already Exist:"+c.getCourseId());
			}
		}
		courses.add(c);
		System.out.println("Course added successfully:"+c.getTitle());
	}
	public Course findCourse(String courseId) throws CourseNotFoundException{
		for(Course x: courses) {
			if(x.getCourseId().equals(courseId)) {
				return x;
			}
		}
		throw new CourseNotFoundException(courseId);
	}
	public void addLesson(Lesson lesson) throws CourseNotFoundException{
		Course c=findCourse(lesson.getCourseId());
		lessons.add(lesson);
		System.out.println("Lesson added successfully: " + lesson.getTopic());
	}
	public void enrollStudent(String enrollmentId, String studentId, String courseId) throws StudentNotFoundException,CourseNotFoundException, InvalidEnrollmentException {
		Student student=findStudent(studentId);
		Course course=findCourse(courseId);
		for(Enrollments x:enrollments) {
			if(x.getCourseId().equals(courseId)&&x.getStudentId().equals(studentId)) {
				throw new InvalidEnrollmentException(
                        "Student already enrolled in this course");
			}
		}
		int totallesson=0;
		for(Lesson x:lessons) {
			if(x.getCourseId().equals(courseId))
			totallesson++;
		}
		Enrollments newenrol=new Enrollments(enrollmentId,studentId,courseId,0,totallesson,0.0);
		enrollments.add(newenrol);

        System.out.println("Student " + student.getName() +" enrolled successfully in course " + course.getTitle());
	}
	public void updateProgress(String studentId, String courseId, int completedLessons) throws InvalidEnrollmentException{
		Enrollments enrolupdate=null;
		
		for(Enrollments x:enrollments) {
			if(x.getStudentId().equals(studentId)&&x.getCourseId().equals(courseId)) {
				enrolupdate=x;
				break;
			}
		}
		if (enrolupdate == null) {
	        throw new InvalidEnrollmentException("Student not enrolled in this course");
	    }
		if(completedLessons>enrolupdate.getTotalLessons()) {
			throw new InvalidEnrollmentException(
                    "Completed lessons exceed total lessons");
		}
		enrolupdate.setCompletedLessons(completedLessons);
		double progress=((double)completedLessons/enrolupdate.getTotalLessons())*100;
		enrolupdate.setProgressPercentage(progress);
		}
	public double getProgress(String studentId, String courseId) throws InvalidEnrollmentException {
	    for (Enrollments e : enrollments) {
	        if (e.getStudentId().equals(studentId) && e.getCourseId().equals(courseId)) {
	            return e.getProgressPercentage();
	        }
	    }
	    throw new InvalidEnrollmentException("Student not enrolled in this course");
	}

	public ArrayList<Enrollments> getStudentEnrollments(String studentId) throws StudentNotFoundException{
		findStudent(studentId);
		ArrayList<Enrollments> res = new ArrayList<>();
		for(Enrollments x:enrollments) {
			if(x.getStudentId().equals(studentId)) {
				res.add(x);
			}
		}
		return res;
	}
	
	public String generateCourseReport(String courseId) {
		Course course=null;
		for(Course c:courses) {
			if(c.getCourseId().equals(courseId)) {
				course=c; 
				break;
				}
			}
		if(course==null) {
			return"Course Not Found";
			}
		int lessoncount=0; 
		for(Lesson l:lessons) {
			if(l.getCourseId().equals(courseId)) {
				lessoncount++;
				}
			}
		int enrolledcount=0;
		double totalprogress=0;
		StringBuilder stulist=new StringBuilder(); 
		for(Enrollments e:enrollments) { 
			if(e.getCourseId().equals(courseId)) {
				enrolledcount++;
				totalprogress+=e.getProgressPercentage(); 
				stulist.append("Student ID:") 
					   .append(e.getStudentId())
					   .append("And their Progress:") 
					   .append(e.getProgressPercentage())
					   .append("%\n");
				}
			} 
		double avgprogress=(enrolledcount==0)?0:totalprogress/enrolledcount;
		String ans="Course ID:"+course.getCourseId()+
				"\nTitle:"+course.getTitle()+
				"\n Category:"+ course.getCategory()+
				"\n Total Lessons:" + lessoncount+
				"\n"+"Enrolled Students: " + enrolledcount + 
				"\n" + "Average Progress: " + String.format("%.2f", avgprogress) + "%\n\n" 
				+"Student Progress \n" +stulist.toString();
		return ans;
		}

}
