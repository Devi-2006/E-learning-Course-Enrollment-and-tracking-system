package com.wipro.elms.main; 
 
import java.util.ArrayList; 
 
import com.wipro.elms.entity.*; 
import com.wipro.elms.service.CourseService; 
import com.wipro.elms.util.*; 
 
public class Main { 
	public static void main(String[] args) { 
	    ArrayList<Student> students = new ArrayList<>(); 
	    students.add(new Student("S001", "Amit Verma")); 

	    ArrayList<Course> courses = new ArrayList<>(); 
	    courses.add(new Course("C001", "Java Programming", "IT")); 

	    ArrayList<Lesson> lessons = new ArrayList<>(); 
	    lessons.add(new Lesson("L001", "C001", "Introduction to Java", 15)); 
	    lessons.add(new Lesson("L002", "C001", "OOP Concepts", 30)); 

	    ArrayList<Enrollments> enrollments = new ArrayList<>(); 

	    CourseService service = new CourseService(students, courses, lessons, enrollments); 

	    try { 
	        service.enrollStudent("E001", "S001", "C001"); 
	        service.updateProgress("S001", "C001", 1); 
	        System.out.println("Progress: " + service.getProgress("S001", "C001") + "%"); 
	        System.out.println("\n Course Report "); 
	        System.out.println(service.generateCourseReport("C001")); 
	    } catch (Exception e) { 
	        System.out.println(e.getMessage()); 
	    } 
	} 
    } 