package com.tss.entitys;

public class Circle implements Shape{
    private double redius;
    public Circle(double redius)
    {
        this.redius=redius;
    }
    @Override
    public void calculate() {
        System.out.println("redius of circle :"+(3.14*redius*redius));
    }
}
