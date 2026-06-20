package com.tss.com.tss.ERP.entity;

public class Notification {
    public void sendSms(StudentEnroll studentEnroll) {
        System.out.println("Congratulations " + studentEnroll.getStudentName() + ", your application is confirmed.");
    }
}
