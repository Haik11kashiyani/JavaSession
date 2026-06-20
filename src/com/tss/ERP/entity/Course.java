package com.tss.com.tss.ERP.entity;

public class Course {

    private String courseName;
    private int courseDurationYear;
    private static int numberOfSeats;
    private long baseFeePerYear = 15000;

    public Course(String courseName, int courseDurationYear) {
        this.courseName = courseName;
        this.courseDurationYear = courseDurationYear;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getCourseDurationYear() {
        return courseDurationYear;
    }

    public void setCourseDurationYear(int courseDurationYear) {
        this.courseDurationYear = courseDurationYear;
    }

    public static int getNumberOfSeats() {
        return numberOfSeats;
    }

    public static void setNumberOfSeats(int numberOfSeats) {
        Course.numberOfSeats = numberOfSeats;
    }

    public long getTotalFee() {
        return baseFeePerYear * courseDurationYear;
    }
}
