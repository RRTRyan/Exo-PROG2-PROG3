package entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;

@Getter
@Setter
@ToString
@AllArgsConstructor
public class Exam {
    private int id;
    private String examName;
    private Course course;
    private LocalDateTime examTime;
    private int weight;
    private GradeHistory gradeHistory;

}
