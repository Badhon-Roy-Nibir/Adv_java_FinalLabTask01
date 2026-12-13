package com.example.universitycourseregistrationsystem.domain;

import java.time.LocalDate;

public class Registration {
    private long id;
    private long studentId;
    private long courseId;
    private LocalDate registrationDate;
    private String status;

    public Registration(long id, long studentId, long courseId, LocalDate registrationDate, String status) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
        this.registrationDate = registrationDate;
        this.status = status;
    }

    public long getId() {
        return id;
    }

    public long getStudentId() {
        return studentId;
    }

    public long getCourseId() {
        return courseId;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStudentId(long studentId) {
        this.studentId = studentId;
    }

    public void setCourseId(long courseId) {
        this.courseId = courseId;
    }

    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
