package org.example;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class StudentSorter {

    public void sortStudents(List<Student> students){
        Collections.sort(students, new Comparator<Student>(){
            @Override
            public int compare(Student s1, Student s2) {
                return Integer.compare(s2.score, s1.score);
            }
        });
    }


    public static class Student {
    String name;
    int score;

        public Student(String name, int score) {
        this.name = name;
        this.score = score;
        }

        @Override
        public String toString() {
        return name + " - " + score;
        }
    }
}
