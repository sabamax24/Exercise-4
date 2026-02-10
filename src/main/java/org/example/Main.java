package org.example;

import java.util.ArrayList;
import java.util.List;

public class Main{

    public static void main(String[] args) {

        System.out.println("Exe-1");

        SchoolSchedule schoolSchedule = new SchoolSchedule();
        schoolSchedule.printScheduleForDay("სამშაბათი");

        System.out.println("Exe-2");

        GeorgianNameGenerator georgianNameGenerator = new GeorgianNameGenerator();
        System.out.println(georgianNameGenerator.getRandomName());

        System.out.println("Exe-3");

        List<Integer> grades = List.of(24,8,33,67,81);
        GradeStats gradeStats = new GradeStats(grades);
        gradeStats.printStats();

        System.out.println("Exe-4");

        EmailValidator emailValidator = new EmailValidator();
        System.out.println(emailValidator.isValid("sabamamba.gmail@com"));
        System.out.println(emailValidator.isValid("sabamamba@gmail.com"));

        System.out.println("Exe-5");

        String input = "SabaსაბაMambaმამბა";
        System.out.println(removeNonGeorgianChars(input));

        System.out.println("Exe-6");

        TestDataFromFile testDataFromFile = new TestDataFromFile();
        List<String> vowelNames = testDataFromFile.getVowelNames("names.txt");
        System.out.println(vowelNames);

        System.out.println("Exe-7");

        List<StudentSorter.Student> students = new ArrayList<>();

        students.add(new StudentSorter.Student("Saba", 81));
        students.add(new StudentSorter.Student("Ani", 90));
        students.add(new StudentSorter.Student("Dobby", 100));

        StudentSorter sorter = new StudentSorter();
        sorter.sortStudents(students);
        System.out.println(students);

    }
    public static String removeNonGeorgianChars(String text){
        return text.replaceAll("[ა-ჰ]","");
    }

}





