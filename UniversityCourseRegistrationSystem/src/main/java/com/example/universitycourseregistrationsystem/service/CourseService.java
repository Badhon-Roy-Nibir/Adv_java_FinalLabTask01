package com.example.universitycourseregistrationsystem.service;

import com.example.universitycourseregistrationsystem.domain.Course;
import com.example.universitycourseregistrationsystem.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CourseService {

    private CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> getAll(){
        return this.courseRepository.getAllCourses();

    }
    public Course getById(long id){
        return this.courseRepository.getCourseById(id);
    }
    public void save(Course course){
        this.courseRepository.saveCourse(course);
    }
    public void update(long id, Course course){
        this.courseRepository.updateCourse(id, course);
    }
    public void delete(long id){
        this.courseRepository.deleteCourse(id);
    }
}
