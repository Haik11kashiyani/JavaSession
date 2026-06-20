package com.tss.com.tss.ERP.entity.Repository;

import com.tss.com.tss.ERP.entity.StudentEnroll;

import java.util.ArrayList;
import java.util.List;

public class Saveindb {
    protected List<StudentEnroll> allRecodes = new ArrayList<>();

    public void save(StudentEnroll studentEnroll) {
        allRecodes.add(studentEnroll);
        System.out.println("Record saved successfully.");
    }

    public void getAllRecodes()
    {
            for(StudentEnroll stud : allRecodes) {
                System.out.println("Name " + "  |   " + "Email" + "  |  " + "Age" + "  |  " + "CourseName" + "  |  " + "ScholarshipName"+ "  |  " + "ScholarshipYear");
                System.out.println(stud.getStudentName() + "  |   " + stud.getStudentEmail() + "  |  " + stud.getStudentAge() + "  |  " + stud.getCourse().getCourseName() + "  |  " + stud.getScholarshipinfo().getScholarshipName()+ "  |  " + stud.getScholarshipinfo().getScholarshipPrice());
            }
    }

}
