package entity;

import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@ToString
public class Student extends Person {
    private String group;
    private List<Exam> exams;

    public Student(int id, String first_name, String last_name, String email, String phone_number, LocalDate birth_date, String group) {
        super(id, first_name, last_name, email, phone_number, birth_date);
        this.group = group;
        this.exams = new ArrayList<>();
    }
}
