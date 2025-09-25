package comparators;

import model.University;
import org.apache.commons.lang3.StringUtils;

public class UniversityProfileComparator  implements UniversityComparator{

    @Override
    public int compare(University university1, University university2) {
        //return StringUtils.compare(university1.getMainProfile().name(), university2.getMainProfile().name());
        return StringUtils.compare(university1.getMainProfile().getTitle(), university2.getMainProfile().getTitle());
    }
}
