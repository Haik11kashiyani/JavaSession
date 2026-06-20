package com.tss.com.tss.ERP.services;

import com.tss.com.tss.ERP.entity.Calculatfees;
import com.tss.com.tss.ERP.entity.Course;
import com.tss.com.tss.ERP.entity.Notification;
import com.tss.com.tss.ERP.entity.Scholarship;
import com.tss.com.tss.ERP.entity.StudentEnroll;
import com.tss.com.tss.ERP.entity.Repository.Saveindb;
import com.tss.com.tss.ERP.entity.helper.StudentValidation;

public class controller {
    protected Scholarship scholarship;
    protected StudentEnroll studentEnroll;
    protected Saveindb saveindb;
    protected Calculatfees calculatfees;
    protected Notification notification;
    protected Course course;
    protected StudentValidation validator;

    public controller(Scholarship scholarship, StudentEnroll studentEnroll, Course course) {
        this.scholarship = scholarship;
        this.studentEnroll = studentEnroll;
        this.course = course;
        this.calculatfees = new Calculatfees();
        this.notification = new Notification();
        this.saveindb = new Saveindb();
        this.validator = new StudentValidation();
    }

    public void processRegistration() {
        if (!validator.isValidEmail(studentEnroll.getStudentEmail())) {
            System.out.println("Error: invalid email address.");
            return;
        }

        if (!validator.ageValidation(studentEnroll.getStudentAge())) {
            return;
        }

        studentEnroll.setCourse(course);
        studentEnroll.setScholarshipinfo(scholarship);

        long fee = calculatfees.calculateFee(course, scholarship);
        System.out.println("Registration completed for " + studentEnroll.getStudentName());
        System.out.println("Course: " + course.getCourseName());
        System.out.println("Duration: " + course.getCourseDurationYear() + " year(s)");
        System.out.println("Scholarship: " + (scholarship != null ? scholarship.getScholarshipName() : "none"));
        System.out.println("Total fee after scholarship: " + fee);

        saveindb.save(studentEnroll);
        notification.sendSms(studentEnroll);

        saveindb.getAllRecodes();
    }

}
