package org.example;

import java.util.List;

public class GradeStats {

    private List<Integer> grades;

    public GradeStats(List<Integer> grades){
        this.grades = grades;
    }

    public Integer minGrade(){
        if (grades.isEmpty())
            return 0;

        Integer min = grades.get(0);

        for (int grade : grades){
            if (min > grade){
                min = grade;
            }
        }
        return min;
    }

    public Integer maxGrade(){
        if (grades.isEmpty())
            return 0;

        Integer max = grades.get(0);

        for (int grade : grades){
            if (max < grade)
                max = grade;
        }
        return max;
    }

    public Double averageGrade(){
        double sum = 0;

        for (double grade : grades){
            sum += grade;
        }
        return sum/grades.size();

    }

    public void printStats(){
        System.out.println("Minimum grade: " + minGrade());
        System.out.println("Maximum grade: " + maxGrade());
        System.out.println("Average grade: " + averageGrade());
    }

}
