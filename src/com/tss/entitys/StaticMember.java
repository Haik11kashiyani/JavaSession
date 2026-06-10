package com.tss.entitys;

public class StaticMember {
    private int a;
    private static int b;
    public  StaticMember(){
        a=0;b=0;
    }
    public static void increment(){
        //a++;
        b++;
    }
    public void show(){
        System.out.println("a ="+a);
        System.out.println("b ="+b);
    }
    {
        System.out.println("non static from class");
    }
    {
        System.out.println("non static member from class"+a);
    }
    static {
        System.out.println("static from class");
    }
    static {
        System.out.println("static member use "+b+"  from class");
    }
}
