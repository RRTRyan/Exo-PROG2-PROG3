package entity;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@ToString
@EqualsAndHashCode
public class Person {
    private int id;
    private String first_name;
    private String last_name;
    private String email;
    private String phone_number;
    private LocalDate birth_date;

    Person(int id,  String first_name, String last_name, String email, String phone_number, LocalDate birth_date) {
        this.id = id;
        this.first_name = first_name;
        this.last_name = last_name;
        this.email = email;
        this.phone_number = phone_number;
        this.birth_date = birth_date;
    }
}
