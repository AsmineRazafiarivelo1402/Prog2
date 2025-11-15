package org.example;

import lombok.*;

import java.time.Instant;
import java.time.LocalDateTime;



@ToString
@EqualsAndHashCode
public class Exam {
    private String examId;
    private String title;
    private LocalDateTime date;
    private Course course;
    private int coefficient;

    public Exam(String examId, String title, LocalDateTime date, Course course, int coefficient) {
        this.examId = examId;
        this.title = title;
        this.date = date;
        this.course = course;
        this.coefficient = coefficient;
    }

    public String getExamId() {
        return examId;
    }

    public void setExamId(String examId) {
        this.examId = examId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public int getCoefficient() {
        return coefficient;
    }

    public void setCoefficient(int coefficient) {
        this.coefficient = coefficient;
    }

    public static double getExamGrade(Exam exam, Student student, Instant t) {
        double initialNote = 0.0;
        for(Note note : student.getNotes()) {
            if(note.getExam().equals(exam)) {
                initialNote = note.getInitialNote();
                for(History history : note.getHistories()) {
                  if(history.getTimechanged().isBefore(LocalDateTime.ofInstant(t, java.time.ZoneId.systemDefault()))) {
                      initialNote = history.getNewNote();
                  }
                }
            }
        }


                double currentNote = initialNote;


        return initialNote;
    }}
