package org.example;

import lombok.*;

import java.util.List;


@ToString
@EqualsAndHashCode
public class Note {

    private Student student;
    private Exam exam;
    private double initialNote;
    private List<History> histories;


    public Note(Student student, Exam exam, double initialNote, List<History> historiesList) {
        this.student = student;
        this.exam = exam;
        this.initialNote = initialNote;
    }



    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Exam getExam() {
        return exam;
    }

    public void setExam(Exam exam) {
        this.exam = exam;
    }

    public double getInitialNote() {
        return initialNote;
    }

    public void setInitialNote(double initialNote) {
        this.initialNote = initialNote;
    }

    public List<History> getHistories() {
        return histories;
    }

    public void setHistories(List<History> histories) {
        this.histories = histories;
    }
}
