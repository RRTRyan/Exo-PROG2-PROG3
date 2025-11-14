import entity.*;

import java.time.Instant;
import java.util.List;

public class DAO {
    public static float getExamGrade(Exam exam, Student student, Instant t) {
        Exam wantedExam = student.getExams().stream().filter(exam1 -> exam1.equals(exam)).toList().getFirst();
        return wantedExam.getGradeHistory().getGrade(t);
    }

    public static float getCourseGrade(Course course, Student student, Instant t) {
        List<Exam> wantedExamList = student.getExams().stream().filter(exam1 -> exam1.getCourse().equals(course)).toList();
        return ((float) wantedExamList.stream().mapToDouble(exam -> exam.getGradeHistory().getGrade(t) * exam.getWeight()).sum()) / wantedExamList.stream().mapToInt(Exam::getWeight).sum();
    }
}
