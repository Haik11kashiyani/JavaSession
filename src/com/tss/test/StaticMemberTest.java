package com.tss.test;

import com.tss.entitys.StaticMember;

public class StaticMemberTest {
    public static void main(String[] args) {
        StaticMember demo1=new StaticMember();
        StaticMember demo2=new StaticMember();
        StaticMember demo3=new StaticMember();

        demo1.show();
        demo2.show();
        demo3.show();

        StaticMember.increment();
        StaticMember.increment();
        StaticMember.increment();

        demo1.show();
        demo2.show();
        demo3.show();



    }static {
        System.out.println("static from main ");
    }{
        System.out.println("non static from class");
    }

}
