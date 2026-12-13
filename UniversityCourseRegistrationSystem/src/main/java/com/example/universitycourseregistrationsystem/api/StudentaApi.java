package com.example.universitycourseregistrationsystem.api;

import com.example.universitycourseregistrationsystem.domain.Student;
import com.example.universitycourseregistrationsystem.service.StudentService;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("api/student")
public class StudentaApi {
    private StudentService studentService;
    public StudentaApi(StudentService studentService){
        this.studentService = studentService;

    }

    @GetMapping()
    public List<Student> getAll(){
        return this.studentService.getAll();
    }
    @GetMapping("/{id}")
    public Student getById(@PathVariable long id){
        return this.studentService.getById(id);
    }
    @PostMapping()
    public void save(Student student){
        this.studentService.save(student);
    }

    @PutMapping()
    public void update(@PathVariable long id, @RequestBody Student student){
        this.studentService.update(id, student);
    }

    @DeleteMapping()
    public void delete(long id){
        this.studentService.delete(id);

    }

}
