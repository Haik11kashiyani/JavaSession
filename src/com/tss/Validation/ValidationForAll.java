package com.tss.Validation;

import java.util.Scanner;

public class ValidationForAll {
    private static final Scanner scanner = new Scanner(System.in);

    public static <t> boolean stringValid(t data) {
        boolean result = false;
        String datatype = data.getClass().getSimpleName();
        if (datatype.equals("String")) {
            result = true;
        }

        return result;
    }

    public static <t> boolean intValid(t data) {
        boolean result = false;
        String datatype = data.getClass().getSimpleName();
        if (datatype.equals("Integer") || datatype.equals("Double") || datatype.equals("Float")) {
            result = true;
        }

        return result;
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

    public static int inputInteger() {
        while (true) {
            try {
                String line = scanner.nextLine();
                return Integer.parseInt(line.trim());
            } catch (Exception e) {
                System.out.println("Enter valid numbers only :");
            }
        }
    }

}