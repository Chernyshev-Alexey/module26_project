package comparators;

import enums.StudentComparatorEnum;
import enums.UniversityComparatorEnum;

public abstract class ComparatorBuilder {

    public static StudentComparator getStudentComparator(StudentComparatorEnum studentComparatorEnum){
        switch(studentComparatorEnum){
            case NAME: return new StudentNameComparator();
            case UNIVERSITY: return new StudentUniversityComparator();
            case COURSE: return new StudentCourseComparator();
            case SCORE: return new StudentScoreComparator();
        };
        return null;
    }

    public static UniversityComparator getUniversityComparator(UniversityComparatorEnum universityComparatorEnum){
        switch (universityComparatorEnum){
            case ID: return new UniversityIdComparator();
            case FULL_NAME: return new UniversityFullNameComparator();
            case SHORT_NAME: return new UniversityShortNameComparator();
            case YEAR_OF_FOUNDATION: return new UniversityFoundationComparator();
            case PROFILE: return new UniversityProfileComparator();
        };
        return null;
    }
}
