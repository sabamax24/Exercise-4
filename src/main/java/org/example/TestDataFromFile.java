package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TestDataFromFile {

    public List<String> getVowelNames(String filePath){
        List<String> result = new ArrayList<>();

        try {
            List<String> names = Files.readAllLines(Path.of(filePath));

            for (String name : names){
                if (name.startsWith("ა") || name.startsWith("ე") || name.startsWith("ი") || name.startsWith("ო") ||
                name.startsWith("უ")){
                    result.add(name);
                }
            }
        } catch (IOException e){
            System.out.println("ფაილი ვერ მოიძებნა");
        }
        return result;
    }
}
