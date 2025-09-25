package enums;

public enum StudyProfile {
    MEDICINE("Медицина"),
    ENGINEERING("Инженерия"),
    COMPUTER_SCIENCE("Информационные технологии"),
    CHEMISTRY("Химия"),
    PHYSICS("Физика"),
    BIOTECH("Биотехнологии"),
    LINGUISTICS("Лингвистика"),
    MATHEMATICS("Математика");

    private String title;

    StudyProfile(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}
