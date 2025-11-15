package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@ToString
@EqualsAndHashCode
public class Tutor extends User {
    private String studentLiaison;
    public Tutor(String userId, String name, String firstName, LocalDate birthDate, String email, String phoneNumber) {
        super(userId, name, firstName, birthDate, email, phoneNumber);
    }

    public String getStudentLiaison() {
        return studentLiaison;
    }

    public void setStudentLiaison(String studentLiaison) {
        this.studentLiaison = studentLiaison;
    }
}
