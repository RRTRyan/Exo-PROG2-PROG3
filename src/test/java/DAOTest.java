import entity.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class DAOTest {

    private Course prog1;
    private Exam exam1;
    private Exam exam2;
    private Grade grade1;
    private Grade grade2;
    private Grade grade3;
    private Grade grade4;
    private Student student1;
    private Tutor tutor1;

    @BeforeEach
    void setUp() {
        Teacher teacher1 = new Teacher(1, "Frederic", "Dupont", "fredericdupont@mail.com", "34567890", LocalDate.of(1995, 4, 2), Specialization.Backend);

        prog1 = new Course(1, "PROG1", 5, teacher1);

        exam1 = new Exam(1, "First PROG1 Exam", prog1, LocalDateTime.of(2025,2,3,14,0,0), 3, new GradeHistory());
        grade1 = new Grade(5, Instant.parse("2025-02-03T16:00:00Z"), "Initial Grade");
        grade2 = new Grade(15, Instant.parse("2025-02-04T10:00:00Z"), "Corrected Grade");
        exam1.getGradeHistory().updateGradeHistory(grade1);
        exam1.getGradeHistory().updateGradeHistory(grade2);

        exam2 = new Exam(2, "Second PROG1 Exam", prog1, LocalDateTime.of(2025,5,6,14,0,0), 5, new GradeHistory());
        grade3 = new Grade(20, Instant.parse("2025-05-06T16:00:00Z"), "Initial Grade");
        grade4 = new Grade(10, Instant.parse("2025-05-10T09:00:00Z"), "Corrected Grade");
        exam2.getGradeHistory().updateGradeHistory(grade3);
        exam2.getGradeHistory().updateGradeHistory(grade4);

        student1 = new Student(1, "Christophe", "Paul", "christophepaul@mail.com", "23456789", LocalDate.of(2005, 5,20), "A1");
        student1.getExams().add(exam1);
        student1.getExams().add(exam2);

        tutor1 = new Tutor(1, "Jean", "Paul", "jeanpaul@mail.com", "12345678", LocalDate.of(1990,2,10), "Father", student1);
    }

    @DisplayName("Exam Grade tests")
    @Test
    void getExamGrade() {
        assertAll(
                () -> assertEquals(0, DAO.getExamGrade(exam1, student1, Instant.parse("2025-02-03T00:00:00Z"))),
                () -> assertEquals(grade1.getGrade(), DAO.getExamGrade(exam1, student1, Instant.parse("2025-02-03T18:00:00Z"))),
                () -> assertEquals(grade2.getGrade(), DAO.getExamGrade(exam1, student1, Instant.parse("2025-02-04T15:00:00Z")))
        );
        assertAll(
                () -> assertEquals(0, DAO.getExamGrade(exam2, student1, Instant.parse("2025-02-03T00:00:00Z"))),
                () -> assertEquals(grade3.getGrade(), DAO.getExamGrade(exam2, student1, Instant.parse("2025-05-07T15:00:00Z"))),
                () -> assertEquals(grade4.getGrade(), DAO.getExamGrade(exam2, student1, Instant.parse("2025-06-11T15:00:00Z")))
        );
    }

    @DisplayName("Course Grade tests")
    @Test
    void getCourseGrade() {
        assertEquals(0, DAO.getCourseGrade(prog1, student1, Instant.parse("2025-01-05T18:00:00Z")));
        assertEquals(11.875, DAO.getCourseGrade(prog1, student1, Instant.parse("2026-02-05T18:00:00Z")));
        assertEquals(18.125, DAO.getCourseGrade(prog1, student1, Instant.parse("2025-05-08T18:00:00Z")));
    }
}