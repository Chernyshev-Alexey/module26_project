package model;

import enums.StudyProfile;

public class Student {
    String fullName;
    String universityId;
    int currentCourseNumber;
    float avgExamScore;

    public String getFullName() {
        return fullName;
    }

    public String getUniversityId() {
        return universityId;
    }

    public int getCurrentCourseNumber() {
        return currentCourseNumber;
    }

    public float getAvgExamScore() {
        return avgExamScore;
    }

    @Override
    public String toString() {
        return "Студент " +
                "по имени " + fullName + '\n' +
                "обучается в университете с кодом '" + universityId + "'\n" +
                "на " + currentCourseNumber + " курсе " + '\n' +
                "и со средним баллом " + avgExamScore + "\n\n";
    }

    public Student(StudentBuilder builder) {
        this.fullName = builder.fullName;
        this.universityId = builder.universityId;
        this.currentCourseNumber = builder.currentCourseNumber;
        this.avgExamScore = builder.avgExamScore;
    }

    public static class StudentBuilder{
        String fullName;
        String universityId;
        int currentCourseNumber;
        float avgExamScore;

        public StudentBuilder() {
        }

        public StudentBuilder setFullName(String fullName) {
            this.fullName = fullName;
            return this;
        }

        public StudentBuilder setUniversityId(String universityId) {
            this.universityId = universityId;
            return this;
        }

        public StudentBuilder setCurrentCourseNumber(int currentCourseNumber) {
            this.currentCourseNumber = currentCourseNumber;
            return this;
        }

        public StudentBuilder setAvgExamScore(float avgExamScore) {
            this.avgExamScore = avgExamScore;
            return this;
        }

        public Student build(){
            return new Student(this);
        }
    }
}
