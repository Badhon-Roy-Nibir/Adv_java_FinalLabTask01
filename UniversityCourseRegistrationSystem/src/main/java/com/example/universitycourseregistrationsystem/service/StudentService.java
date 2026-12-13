package com.example.universitycourseregistrationsystem.service;

import com.example.universitycourseregistrationsystem.domain.Student;
import com.example.universitycourseregistrationsystem.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getAll(){
        return this.studentRepository.getAllStudents();
    }
    public Student getById(long id){
        return this.studentRepository.getStudentById(id);
    }
    public void save(Student student){
        this.studentRepository.saveStudent(student);
    }
    public void update(long id, Student student){
        this.studentRepository.updateStudent(id,student);
    }
    public void delete(long id){
        this.studentRepository.deleteStudent(id);
    }

}
