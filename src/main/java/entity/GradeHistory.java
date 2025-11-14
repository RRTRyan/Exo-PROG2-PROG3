package entity;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.Instant;
import java.util.Comparator;
import java.util.List;

@Getter
@Setter
@ToString
public class GradeHistory {
    private List<Grade> gradeList;

    public void updateGradeHistory(Grade grade) {
        this.gradeList.add(grade);
    }

    public float getGrade(Instant time) {
        return gradeList.stream()
                .filter(grade -> grade.getTime().isBefore(time))
                .sorted(Comparator.comparing(Grade::getTime).reversed())
                .toList().getFirst().getGrade();
    }
}
