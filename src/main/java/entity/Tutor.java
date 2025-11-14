package entity;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@Getter
@Setter
@ToString
public class Tutor extends Person {
    private String affiliation;
    private Student tutoredStudent;

    public Tutor(int id, String first_name, String last_name, String email, String phone_number, LocalDate birth_date, String affiliation, Student tutoredStudent) {
        super(id, first_name, last_name, email, phone_number, birth_date);
        this.affiliation = affiliation;
        this.tutoredStudent = tutoredStudent;
    }
}
