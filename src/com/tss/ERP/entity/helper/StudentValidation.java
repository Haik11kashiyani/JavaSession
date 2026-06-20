package com.tss.com.tss.ERP.entity.helper;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StudentValidation {
    static Scanner scanner=new Scanner(System.in);
    public int InputValidation()
    {
        System.out.println("Enter Age :");

        while (true) {
            try {
                String line = scanner.nextLine();
                return Integer.parseInt(line.trim());
            } catch (Exception e) {
                System.out.println("Enter valid numbers only :");
            }
        }
    }
    public static String inputString() {
        while (true) {
            try {
                return scanner.nextLine();
            } catch (Exception e) {
                System.out.println("Enter valid strings");
                scanner.nextLine();
            }
        }
    }

    private static final String EMAIL_REGEX =
            "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
    private static final Pattern pattern = Pattern.compile(EMAIL_REGEX);

    public  boolean isValidEmail(String email) {
        if (email == null) {
            return false;
        }
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

    public boolean ageValidation(int age)
    {
        if (age<15)
        {    System.out.println("student must be 15 years old");

        return false;
        }

        return true;
    }


}
