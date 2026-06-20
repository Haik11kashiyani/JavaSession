package com.tss.com.tss.ERP.entity;

public class Scholarship {
    private String scholarshipName;
    private long scholarshipPrice;
    public Scholarship(String scholarshipName, long scholarshipPrice) {
        this.scholarshipName = scholarshipName;
        this.scholarshipPrice = scholarshipPrice;
    }

    public String getScholarshipName() {
        return scholarshipName;
    }

    public void setScholarshipName(String scholarshipName) {
        this.scholarshipName = scholarshipName;
    }

    public long getScholarshipPrice() {
        return scholarshipPrice;
    }

    public void setScholarshipPrice(long scholarshipPrice) {
        this.scholarshipPrice = scholarshipPrice;
    }
}
