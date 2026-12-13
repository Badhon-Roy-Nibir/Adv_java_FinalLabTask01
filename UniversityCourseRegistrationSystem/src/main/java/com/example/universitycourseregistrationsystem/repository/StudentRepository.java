package com.example.universitycourseregistrationsystem.repository;

import com.example.universitycourseregistrationsystem.domain.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepository {
    private static List<Student> students = new ArrayList<>();

    static {
        students.add(new Student(1,"Badhon", "badhon@gmail.com", "01899999999", "CS"));
        students.add(new Student(2,"Roy", "roy@gmail.com", "01899999999", "CS"));
        students.add(new Student(3,"Nibir", "nibir@gmail.com", "01899999999", "CS"));
        students.add(new Student(4,"Moitry", "moitry@gmail.com", "01899999999", "CS"));
        students.add(new Student(5,"dipa", "dipa@gmail.com", "01899999999", "CS"));
        students.add(new Student(6,"digonto", "digonto@gmail.com", "01899999999", "CS"));
    }

    public List<Student> getAllStudents(){
        return students;
    }
    public Student getStudentById(long id){
        for(Student s: students){
            if(s.getId() == id){
                return s;
            }
        }
        return null;
    }

    public void saveStudent(Student student){
        students.add(student);
        System.out.println("Student Added!");

    }
    public void updateStudent(long id, Student student){
        for(Student s: students){
            if (s.getId() == id){
                s.setName(student.getName());
                s.setDepartment(student.getDepartment());
                s.setEmail(student.getEmail());
                s.setPhone(student.getPhone());
                System.out.println("Student updated!");
            }
        }

    }

    public void deleteStudent(long id){
        Student s = getStudentById(id);
        students.remove(s);
        System.out.println("student deleted!");
    }
    public int count(){
        return students.size();
    }
}
