import comparators.*;
import enums.StudentComparatorEnum;
import enums.StudyProfile;
import enums.UniversityComparatorEnum;
import io.ExcelReader;
import model.Student;
import model.University;

import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        //task1();
        //task2();
        //task3();
        task4();

    }

    public static void task4(){
        String filePath = "src\\main\\resources\\universityInfo.xlsx";

        Comparator<Student> studentNameComparator = ComparatorBuilder.getStudentComparator(StudentComparatorEnum.NAME);
        Comparator<Student> studentUniversityComparator = ComparatorBuilder.getStudentComparator(StudentComparatorEnum.UNIVERSITY);
        Comparator<Student> studentCourseComparator = ComparatorBuilder.getStudentComparator(StudentComparatorEnum.COURSE);
        Comparator<Student> studentScoreComparator = ComparatorBuilder.getStudentComparator(StudentComparatorEnum.SCORE);

        List<Student> studentList = ExcelReader.readStudents(filePath);
        studentList.stream()
                .sorted(studentNameComparator)
                .forEach(System.out::println);

        Comparator<University> universityIdComparator = ComparatorBuilder.getUniversityComparator(UniversityComparatorEnum.ID);
        Comparator<University> universityFullNameComparator = ComparatorBuilder.getUniversityComparator(UniversityComparatorEnum.FULL_NAME);
        Comparator<University> universityShortNameComparator = ComparatorBuilder.getUniversityComparator(UniversityComparatorEnum.SHORT_NAME);
        Comparator<University> universityFoundationComparator = ComparatorBuilder.getUniversityComparator(UniversityComparatorEnum.YEAR_OF_FOUNDATION);
        Comparator<University> universityProfileComparator = ComparatorBuilder.getUniversityComparator(UniversityComparatorEnum.PROFILE);

        List<University> universityList = ExcelReader.readUniversity(filePath);
        universityList.stream()
                .sorted(universityProfileComparator)
                .forEach(System.out::println);
    }

    public static void task3(){
        University university1 = new University.UniversityBuilder()
                .setId("A1")
                .setFullName("Московский государственный университет")
                .setShortName("МГУ")
                .setYearOfFoundation(1830)
                .setMainProfile(StudyProfile.MATHEMATICS)
                .build();

        University university2 = new University.UniversityBuilder()
                .setId("Б2")
                .setFullName("Ульяновский государственный технический университет")
                .setShortName("УлГТУ")
                .setYearOfFoundation(1950)
                .setMainProfile(StudyProfile.ENGINEERING)
                .build();

        System.out.println(new UniversityIdComparator().compare(university1, university2));
        System.out.println(new UniversityFullNameComparator().compare(university1, university2));
        System.out.println(new UniversityShortNameComparator().compare(university1, university2));
        System.out.println(new UniversityFoundationComparator().compare(university1, university2));

        System.out.println(university2.getMainProfile().name());
    }

    public static void task2(){
        Student student1 = new Student.StudentBuilder()
                .setFullName("Иванов Иван")
                .setUniversityId("А1")
                .setAvgExamScore(4.5f)
                .setCurrentCourseNumber(3)
                .build();

        Student student2 = new Student.StudentBuilder()
                .setFullName("Петров Петр")
                .setUniversityId("Б2")
                .setAvgExamScore(4.2f)
                .setCurrentCourseNumber(4)
                .build();

        System.out.println(new StudentNameComparator().compare(student1, student2));
        System.out.println(new StudentUniversityComparator().compare(student1, student2));
        System.out.println(new StudentCourseComparator().compare(student1, student2));
        System.out.println(new StudentScoreComparator().compare(student1, student2));

    }

    public static void task1(){
        String filePath = "src\\main\\resources\\universityInfo.xlsx";

        System.out.println(ExcelReader.readStudents(filePath));
        System.out.println(ExcelReader.readUniversity(filePath));
    }

}
