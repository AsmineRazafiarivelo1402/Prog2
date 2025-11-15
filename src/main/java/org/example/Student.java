package org.example;

import lombok.*;

import java.time.LocalDate;
import java.util.List;


@ToString
@EqualsAndHashCode
public class Student extends User {

    private  Groupe group;
    enum Groupe {
        K1, K2, K3, K4, K5
    }
    private Tutor tutor;
    private List<Note> notes;

    public Student(String userId, String name, String firstName, LocalDate birthDate, String email, String phoneNumber, Groupe group, Tutor tutor, List<Note> notes) {
        super(userId, name, firstName, birthDate, email, phoneNumber);
        this.group = group;
        this.tutor = tutor;
        this.notes = notes;
    }

    public Groupe getGroup() {
        return group;
    }

    public void setGroup(Groupe group) {
        this.group = group;
    }

    public Tutor getTutor() {
        return tutor;
    }

    public void setTutor(Tutor tutor) {
        this.tutor = tutor;
    }

    public List<Note> getNotes() {
        return notes;
    }

    public void setNotes(List<Note> notes) {
        this.notes = notes;
    }
}
