/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author LoQ
 */
public class KRS {
    
    private int krsID;
    private Student student;
    private Lecturer lecturer;
    private Course course;
    private int semester;
    private double score;
    private String grade;
    
    public KRS(Student student, Lecturer lecturer, Course course, int semester, double score) {
        this.student = student;
        this.lecturer = lecturer;
        this.course = course;
        this.semester = semester;
        this.score = score;
        setGrade();
    }

    public int getKrsID() {
        return krsID;
    }

    public void setKrsID(int krsID) {
        this.krsID = krsID;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Lecturer getLecturer() {
        return lecturer;
    }

    public void setLecturer(Lecturer lecturer) {
        this.lecturer = lecturer;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
        setGrade();
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade() {

        if (score >= 85) {
        grade = "A";
    } else if (score >= 70) {
        grade = "B";
    } else if (score >= 55) {
        grade = "C";
    } else if (score >= 40) {
        grade = "D";
    } else {
        grade = "E";
    }
    }
}
