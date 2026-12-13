package com.example.universitycourseregistrationsystem.api;

import com.example.universitycourseregistrationsystem.domain.Course;
import com.example.universitycourseregistrationsystem.service.CourseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/course")
public class CourseApi {
    private CourseService courseService;

    public CourseApi(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping()
    public List<Course> getAll(){
        return this.courseService.getAll();
    }
    @GetMapping("/{id}")
    public Course getById(@PathVariable long id){
        return this.courseService.getById(id);
    }
    @PostMapping()
    public void save(Course course){
        this.courseService.save(course);
    }
    @PutMapping()
    public void update(@PathVariable long id, @RequestBody Course course){
        this.courseService.update(id,course);
    }
    @DeleteMapping()
    public void delete(@PathVariable long id){
        this.courseService.delete(id);

    }
}
