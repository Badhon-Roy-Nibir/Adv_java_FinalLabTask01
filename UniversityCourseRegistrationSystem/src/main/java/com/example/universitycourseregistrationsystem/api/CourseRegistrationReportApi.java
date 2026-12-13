package com.example.universitycourseregistrationsystem.api;

import com.example.universitycourseregistrationsystem.domain.Course;
import com.example.universitycourseregistrationsystem.domain.Registration;
import com.example.universitycourseregistrationsystem.domain.Student;
import com.example.universitycourseregistrationsystem.service.CourseService;
import com.example.universitycourseregistrationsystem.service.RegistrationService;
import com.example.universitycourseregistrationsystem.service.StudentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/course/Registration")
public class CourseRegistrationReportApi {

    private CourseService courseService;
    private RegistrationService registrationService;
    private StudentService studentService;

    public CourseRegistrationReportApi(CourseService courseService, RegistrationService registrationService, StudentService studentService) {
        this.courseService = courseService;
        this.registrationService = registrationService;
        this.studentService = studentService;
    }

    @GetMapping
    public List<Map<String, Object>> getAll() {

        List<Registration> registrationList = this.registrationService.getAll();

        List<Map<String, Object>> response = new ArrayList<>();

        for (Registration r : registrationList) {

            Student student = this.studentService.getById(r.getStudentId());

            Course course = this.courseService.getById(r.getCourseId());

            Map<String, Object> registrationData = new HashMap<>();

            registrationData.put("registrationId", r.getId());
            registrationData.put("studentId", r.getStudentId());
            registrationData.put("courseId", r.getCourseId());

            Map<String, Object> studentData = new HashMap<>();

            studentData.put("id", student.getId());
            studentData.put("name", student.getName());


            Map<String, Object> courseData = new HashMap<>();

            courseData.put("id", course.getId());
            courseData.put("courseCode", course.getCourseCode());
            courseData.put("courseName", course.getCourseName());
            courseData.put("credit", course.getCredit());
            courseData.put("semester", course.getSemester());

            registrationData.put("student", studentData);
            registrationData.put("course", courseData);

            response.add(registrationData);
        }

        return response;
    }
}
