package entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@AllArgsConstructor
public class Course {
    private int id;
    private String courseName;
    private int credits;
    private Teacher teacher;
}
