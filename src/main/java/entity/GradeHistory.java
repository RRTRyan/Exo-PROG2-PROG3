package entity;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Getter
@Setter
@ToString
public class GradeHistory {
    private List<Grade> gradeList;

    public GradeHistory() {
        gradeList = new ArrayList<>();
    }

    public void updateGradeHistory(Grade grade) {
        this.gradeList.add(grade);
    }

    public float getGrade(Instant time) {
        return gradeList.stream()
                .filter(grade -> grade.getTime().isBefore(time)).max(Comparator.comparing(Grade::getTime)).orElse(new Grade(0,Instant.now(),"No grades yet")).getGrade();
    }
}
