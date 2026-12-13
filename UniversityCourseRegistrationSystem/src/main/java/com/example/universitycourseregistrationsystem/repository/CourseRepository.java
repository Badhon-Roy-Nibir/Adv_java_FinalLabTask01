package com.example.universitycourseregistrationsystem.repository;

import com.example.universitycourseregistrationsystem.domain.Course;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CourseRepository {
    private static List<Course> courses = new ArrayList<>();

    static {
        courses.add(new Course(1,"CSE101", "C++", 3, "FALL"));
        courses.add(new Course(2,"CSE201", "Java", 3, "FALL"));
        courses.add(new Course(3,"CSE301", "C#", 3, "SUMMER"));
        courses.add(new Course(4,"CSE401", ".Net", 3, "FALL"));
        courses.add(new Course(5,"CSE501", "Spring Boot", 3, "SPRING"));
    }


    public List<Course> getAllCourses(){
        return courses;
    }

    public Course getCourseById(long id){
        for(Course c:  courses){
            if(c.getId() == id){
                return c;
            }
        }
        return null;
    }
    public void saveCourse(Course course){
        courses.add(course);
    }
    public void updateCourse(long id, Course course){
        for(Course c: courses){
            if(c.getId() == id){
                c.setCourseCode(course.getCourseCode());
                c.setCourseName(course.getCourseName());
                c.setCredit(course.getCredit());
                c.setSemester(course.getSemester());
            }
        }

    }
    public void deleteCourse(long id){
        Course c = getCourseById(id);
        courses.remove(c);

    }
    public int count(){
        return courses.size();
    }
}

