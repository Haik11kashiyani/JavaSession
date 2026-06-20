package com.tss.com.tss.ERP.entity;

public class StudentEnroll {

    private String studentName;
    private String studentEmail;
    private int studentAge;
    private Course course;
    private Scholarship scholarshipinfo;

    public StudentEnroll(String studentName, String studentEmail, int studentAge, Course course, Scholarship scholarship) {
        this.studentName = studentName;
        this.studentEmail = studentEmail;
        this.studentAge = studentAge;
        this.course = course;
        this.scholarshipinfo = scholarship;
    }


    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentEmail() {
        return studentEmail;
    }

    public void setStudentEmail(String studentEmail) {
        this.studentEmail = studentEmail;
    }

    public int getStudentAge() {
        return studentAge;
    }

    public void setStudentAge(int studentAge) {
        this.studentAge = studentAge;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public Scholarship getScholarshipinfo() {
        return scholarshipinfo;
    }

    public void setScholarshipinfo(Scholarship scholarshipinfo) {
        this.scholarshipinfo = scholarshipinfo;
    }

    @Override
    public String toString() {
        return "StudentEnroll{" +
                "studentName='" + studentName + '\'' +
                ", studentEmail='" + studentEmail + '\'' +
                ", studentAge=" + studentAge +
                ", course=" + (course != null ? course.getCourseName() : "none") +
                ", scholarship=" + (scholarshipinfo != null ? scholarshipinfo.getScholarshipName() : "none") +
                '}';
    }
}
