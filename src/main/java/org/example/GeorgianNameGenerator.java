package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class GeorgianNameGenerator {

    List<String> fullName = new ArrayList<>(Arrays.asList("საბა მახარაძე", "გიორგი ჯაფარიძე", "ირაკლი ყიფიანი"));

    public String getRandomName(){
        Random random = new Random();
        int index = random.nextInt(fullName.size());
        return fullName.get(index);
    }

}
