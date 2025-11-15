package org.example;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.rmi.UnexpectedException;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.FormatFlagsConversionMismatchException;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.jupiter.api.Assertions.*;

class ExamTest {
    static Tutor aina = new Tutor("TUT24245","RAZAKAMANANA", "Ny Aina", LocalDate.of(1998, 4, 15), "ainarazakamanana@gmail.com", "0201457896");
    private static List<History> histories = new ArrayList<>();
    static List<Note> notes = new ArrayList<>();
    static Student asmine = new Student("STD24177","RAZAFIARIVELO","Miriame Asmine", LocalDate.of(2003, 2, 14), "riame@mail.hei", "0383288233", Student.Groupe.K1,aina,notes);

    static Enseignant tsilavina = new Enseignant("ENS21014","Tsilavina","RATSILAVINA", LocalDate.of(1998, 4, 15), "tsilavina@gmail.com","0345678", Enseignant.Speciality.DATASCIENCE);
    static Course math = new Course("C1", Course.Label.MATHS,6,tsilavina);
    static Exam exam = new Exam("EXAM1", "Math", LocalDateTime.of(2021, 04, 24, 14, 33, 48, 123456789), math,6);

   static List<History> historiesList = new ArrayList<>();


    static Note note1 = new Note(asmine,exam,15,historiesList);


    @Test
    void getExamGrade_Okey() {

        assertEquals(                0,Exam.getExamGrade(exam,asmine, Instant.now()));
        assertNotEquals(15,Exam.getExamGrade(exam,asmine, Instant.now().plusSeconds(-100000000)));


    }
    @Test
    void getExamGrade_Not_Okey() {assertNotEquals(15,Exam.getExamGrade(exam,asmine, Instant.now().plusSeconds(100000000)));
    }

    @Test
    void getCourseGrade_Okey() {
        assertEquals(0,Course.getCourseGrade(math,asmine, Instant.now()));
    }

    @Test
    void getCourseGrade_Not_Okey() {

        assertNotEquals(15,Course.getCourseGrade(math,asmine, Instant.now().plusSeconds(-100000000)));
    }
}
