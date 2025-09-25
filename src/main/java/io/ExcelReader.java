package io;

import model.Student;
import model.University;
import enums.StudyProfile;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

public abstract class ExcelReader {

    public static List<Student> readStudents(String filePath){

        List<Student> list = new ArrayList<>();

        try(FileInputStream fis = new FileInputStream(filePath);

            Workbook workbook = new XSSFWorkbook(fis);){
            Sheet sheet = workbook.getSheet("Студенты");

            for(Row row: sheet){

                if(row.getRowNum() == 0) continue; //пропускаем шапку таблицы

                String universityId = getStringCellValue(row, 0);
                String fullName = getStringCellValue(row, 1);
                int currentCourseNumber = (int) getNumericCellValue(row, 2);
                float avgExamScore = (float) getNumericCellValue(row, 3);

                //Если какой-либо из полей не прочиталось, то не создаем студента.
                if( universityId.length() == 0
                        || fullName.length() == 0
                        || currentCourseNumber == 0
                        || avgExamScore == 0){
                    System.out.println("Ошибка в строке " + row.getRowNum() + ". Строка пропущена");
                }

                Student student = new Student.StudentBuilder()
                        .setFullName(fullName)
                        .setUniversityId(universityId)
                        .setCurrentCourseNumber(currentCourseNumber)
                        .setAvgExamScore(avgExamScore)
                        .build();

                list.add(student);
            }

        } catch (Exception e){
            e.printStackTrace();
        }

        return list;
    }

    public static List<University> readUniversity(String filePath){

        List<University> list = new ArrayList<>();

        try(FileInputStream fis = new FileInputStream(filePath);

            Workbook workbook = new XSSFWorkbook(fis);){

            Sheet sheet = workbook.getSheet("Университеты");

            for(Row row: sheet){

                if(row.getRowNum() == 0) continue; //пропускаем шапку таблицы

                String id = getStringCellValue(row, 0);
                String fullName = getStringCellValue(row, 1);
                String shortName = getStringCellValue(row, 2);
                int yearOfFoundation = (int) getNumericCellValue(row, 3);
                StudyProfile mainProfile = StudyProfile.valueOf(getStringCellValue(row, 4));

                //Если какой-либо из полей не прочиталось, то не создаем студента.
                if( id.length() == 0
                        || fullName.length() == 0
                        || shortName.length() == 0
                        || yearOfFoundation == 0){
                    System.out.println("Ошибка в строке " + row.getRowNum() + ". Строка пропущена");
                }

                University university = new University.UniversityBuilder()
                        .setId(id)
                        .setFullName(fullName)
                        .setShortName(shortName)
                        .setYearOfFoundation(yearOfFoundation)
                        .setMainProfile(mainProfile)
                        .build();

                list.add(university);
            }

        } catch (Exception e){
            e.printStackTrace();
        }

        return list;
    }

    private static String getStringCellValue(Row row, int columnNum){
        Cell cell = row.getCell(columnNum);
        if(cell.getCellType() == CellType.STRING) {
            return cell.getStringCellValue();
        } else {
            System.out.println("Неверное значение в строке " + row.getRowNum() + ", столбец " + columnNum);
            return "";
        }
    }

    private static double getNumericCellValue(Row row, int columnNum){
        Cell cell = row.getCell(columnNum);
        if(cell.getCellType() == CellType.NUMERIC) {
            return cell.getNumericCellValue();
        } else {
            System.out.println("Неверное значение в строке " + row.getRowNum() + ", столбец " + columnNum);
            return 0;
        }
    }
}
