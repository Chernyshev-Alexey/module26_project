package comparators;

import model.Student;

public class StudentScoreComparator implements StudentComparator{
    @Override
    public int compare(Student student1, Student student2) {
        return (int) ((student1.getAvgExamScore() - student2.getAvgExamScore()) * 100);
    }
}
