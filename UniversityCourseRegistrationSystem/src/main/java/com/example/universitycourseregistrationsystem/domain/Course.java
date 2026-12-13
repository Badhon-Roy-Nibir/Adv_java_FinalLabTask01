package com.example.universitycourseregistrationsystem.domain;

public class Course {
    private long id;
    private String courseCode;
    private String courseName;
    private int credit;
    private String semester;


    public Course(long id, String courseCode, String courseName, int credit, String semester) {
        this.id = id;
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.credit = credit;
        this.semester = semester;
    }

    public long getId() {
        return id;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getCredit() {
        return credit;
    }

    public String getSemester() {
        return semester;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setCredit(int credit) {
        this.credit = credit;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }
}
