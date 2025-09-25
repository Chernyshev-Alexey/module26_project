package comparators;

import model.University;


public class UniversityFoundationComparator   implements UniversityComparator{
    @Override
    public int compare(University university1, University university2) {
        return university1.getYearOfFoundation() - university2.getYearOfFoundation();
    }
}
