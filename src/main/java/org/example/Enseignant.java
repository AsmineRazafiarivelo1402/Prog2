package org.example;

import lombok.*;

import java.time.LocalDate;

@ToString
@EqualsAndHashCode
public class Enseignant extends User {

    private Speciality speciality;
    enum Speciality{
        FRONTEND, BACKEND, DEVOPS, DATASCIENCE, SECURITY
    };

    public Speciality getSpeciality() {
        return speciality;
    }

    public void setSpeciality(Speciality speciality) {
        this.speciality = speciality;
    }

    public Enseignant(String userId, String name, String firstName, LocalDate birthDate, String email, String phoneNumber, Speciality speciality) {
        super(userId, name, firstName, birthDate, email, phoneNumber);
        this.speciality = speciality;
    }
}
