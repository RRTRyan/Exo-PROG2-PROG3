package entity;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@Getter
@Setter
@ToString
public class Teacher extends Person {
    private Specialization specialization;

    public Teacher(int id, String first_name, String last_name, String email, String phone_number, LocalDate birth_date, Specialization specialization) {
        super(id, first_name, last_name, email, phone_number, birth_date);
        this.specialization = specialization;
    }
}
