package comparators;

import model.Student;

public class StudentCourseComparator implements StudentComparator{
    @Override
    public int compare(Student student1, Student student2) {
        return student1.getCurrentCourseNumber() - student2.getCurrentCourseNumber();
    }
}
