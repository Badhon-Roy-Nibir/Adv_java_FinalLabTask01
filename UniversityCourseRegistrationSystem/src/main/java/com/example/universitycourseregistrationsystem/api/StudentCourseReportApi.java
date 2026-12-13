package com.example.universitycourseregistrationsystem.api;

import com.example.universitycourseregistrationsystem.domain.Student;
import com.example.universitycourseregistrationsystem.domain.Course;
import com.example.universitycourseregistrationsystem.domain.Registration;

import com.example.universitycourseregistrationsystem.service.CourseService;
import com.example.universitycourseregistrationsystem.service.StudentService;
import com.example.universitycourseregistrationsystem.service.RegistrationService;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/student/course")
public class StudentCourseReportApi {

    private StudentService studentService;
    private CourseService courseService;
    private RegistrationService registrationService;

    public StudentCourseReportApi(
            StudentService studentService,
            CourseService courseService,
            RegistrationService registrationService) {

        this.studentService = studentService;
        this.courseService = courseService;
        this.registrationService = registrationService;
    }

    @GetMapping("/{id}")
    public Object getAll(@PathVariable long id) {

        Student student = this.studentService.getById(id);

        List<Registration> registrations = this.registrationService.getAll();

        List<Map<String, Object>> courses = new ArrayList<>();

        for (Registration r : registrations) {

            if (r.getStudentId() == id) {

                Course course = this.courseService.getById(r.getCourseId());

                Map<String, Object> courseData = new HashMap<>();

                courseData.put("id", course.getId());
                courseData.put("courseCode", course.getCourseCode());
                courseData.put("courseName", course.getCourseName());
                courseData.put("credit", course.getCredit());
                courseData.put("semester", course.getSemester());

                courses.add(courseData);
            }
        }

        Map<String, Object> response = new HashMap<>();

        response.put("student", student);
        response.put("registeredCourses", courses);

        return response;
    }
}