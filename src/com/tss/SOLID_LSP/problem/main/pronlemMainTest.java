package com.tss.SOLID_LSP.problem.main;

import com.tss.SOLID_LSP.problem.entity.Bird;

import com.tss.SOLID_LSP.problem.entity.normalBrid;
import com.tss.SOLID_LSP.problem.entity.sparrow;

public class pronlemMainTest {
    public static void main(String[] args) {
        Bird flyingBird = new Bird();

        normalBrid normalbird =new normalBrid();

        flyingBird.fly();

        try {

            normalbird.fly();
        }catch (Exception e)
            {
                System.out.println(e);
            }





    }
}