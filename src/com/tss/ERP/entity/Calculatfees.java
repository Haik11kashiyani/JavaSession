package com.tss.com.tss.ERP.entity;

public class Calculatfees {
    public long calculateFee(Course course, Scholarship scholarship) {
        long fee = course.getTotalFee();
        if (scholarship != null) {
            fee = Math.max(0, fee - scholarship.getScholarshipPrice());
        }
        return fee;
    }
}
