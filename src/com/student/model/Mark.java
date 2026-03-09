package com.student.model;

public class Mark {

    private int    studentId;
    private int    courseId;
    private double marks;

    public Mark(int studentId, int courseId, double marks) {
        this.studentId = studentId;
        this.courseId  = courseId;
        this.marks     = marks;
    }

    public int    getStudentId() { return studentId; }
    public int    getCourseId()  { return courseId; }
    public double getMarks()     { return marks; }

    public void setMarks(double marks) { this.marks = marks; }

    @Override
    public String toString() {
        return "Student ID: " + studentId + " | Course ID: " + courseId + " | Mark: " + marks;
    }
}