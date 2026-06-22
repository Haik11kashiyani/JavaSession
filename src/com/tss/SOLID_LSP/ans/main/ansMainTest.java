package com.tss.SOLID_LSP.ans.main;

import com.tss.SOLID_LSP.ans.entity.FlyingBird;
import com.tss.SOLID_LSP.ans.entity.normalBrid;
import com.tss.SOLID_LSP.ans.entity.sparrow;

public class ansMainTest {
    public static void main(String[] args) {
        FlyingBird flyingBird = new FlyingBird();
         sparrow sp=new sparrow();
        normalBrid normalbird =new normalBrid();

            sp.eat();
            sp.fly();
            flyingBird.fly();
            flyingBird.eat();

            normalbird.eat();
            normalbird.swim();

    }
}