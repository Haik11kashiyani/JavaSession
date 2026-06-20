package com.tss.com.tss.ERP.main;

import com.tss.com.tss.ERP.entity.Course;
import com.tss.com.tss.ERP.entity.Scholarship;
import com.tss.com.tss.ERP.entity.StudentEnroll;
import com.tss.com.tss.ERP.services.controller;

public class mainTest {
    public static void main(String[] args) {
        Course course = new Course("MBA", 2);
        Scholarship scholarship = new Scholarship("DigitalGujrat", 12000);
        StudentEnroll studentEnroll = new StudentEnroll("Hardik", "abc123@gmail.com", 19, course, scholarship);

        controller mainservice = new controller(scholarship, studentEnroll, course);
        mainservice.processRegistration();

    }
}
