package com.tss.entitys;

public class Rectangle implements Shape{
    private double width;
    private double breadth;

    public Rectangle(double width,double breadth){
        this.breadth=breadth;
        this.width=width;
    }

    @Override
    public void calculate() {
        System.out.println("Rectangle :"+(width*breadth));
    }
}
