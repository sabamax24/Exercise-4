package org.example;

public class EmailValidator {

    public boolean isValid(String email){
        int atSymbol = email.indexOf('@');
        int dotSymbol = email.lastIndexOf('.');

        if (dotSymbol < atSymbol)
            return false;

        else /* სხვა ჩეკებიც შეიძლება დავადოთ რომ ბოლო ან პირველი არ იყოს ეს სიმბოლოები მაგრამ ამოცანა ითხოვს
             უბრალოდ სწორ თანმიმდევრობას, ასე რომ დავტოვე მხოლოდ ერთი ჩეკი */
            return true;
    }
}
