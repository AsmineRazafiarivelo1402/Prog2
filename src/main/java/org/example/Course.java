
package org.example;

import lombok.*;

import java.time.Instant;


@ToString

@EqualsAndHashCode
public class Course {
    private String courseId;
    private Label label;
    public enum Label{
            PROG1,PROG2, SYS1, SYS2, DATA1, MATHS
    }
    private int credits;
    private Enseignant enseignant;

    public Course(String courseId, Label label, int credits, Enseignant enseignant) {
        this.courseId = courseId;
        this.label = label;
        this.credits = credits;
        this.enseignant = enseignant;
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public Label getLabel() {
        return label;
    }

    public void setLabel(Label label) {
        this.label = label;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public Enseignant getEnseignant() {
        return enseignant;
    }

    public void setEnseignant(Enseignant enseignant) {
        this.enseignant = enseignant;
    }

    public static double getCourseGrade(Course course, Student student, Instant t) {
        double totalNotes = 0.0;
        int totalCoefficients = 0;

        for (Note note : student.getNotes()) {
            if (note.getExam().getCourse().equals(course)) {
                double examGrade = Exam.getExamGrade(note.getExam(), student, t);
                int coefficient = note.getExam().getCoefficient();

                totalNotes += examGrade * coefficient;
                totalCoefficients += coefficient;
            }
        }

        if (totalCoefficients == 0) {
            return 0.0;
        }

        return totalNotes / totalCoefficients;
    }

}
