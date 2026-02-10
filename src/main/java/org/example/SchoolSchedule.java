package org.example;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SchoolSchedule {

    Map<String, List<String>> user = new HashMap<>();

    public SchoolSchedule(){

        user.put("ორშაბათი", Arrays.asList("ქიმია,ფიზიკა,ბიოლოგია"));
        user.put("სამშაბათი", Arrays.asList("მათემატიკა,ქართული,ინგლისური"));
        user.put("ოთხშაბათი", Arrays.asList("ქიმია,ხელოვნება,ფრანგული"));
        user.put("ხუთშაბათი", Arrays.asList("სპორტი,ფიზიკა,მათემატიკა"));
        user.put("პარასკევი", Arrays.asList("მათემატიკა,ქართული,ბიოლოგია"));
    }

    public void printScheduleForDay(String day){
        System.out.println(user.get(day));
    }

}
