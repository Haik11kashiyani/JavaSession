package com.tss.test;

import com.tss.entitys.Circle;
import com.tss.entitys.Rectangle;
import com.tss.entitys.Shape;

public class ShapeTest {
    public static void main(String[] args) {
        Shape circle=new Circle(10);
        Shape rectangle = new Rectangle(10,20);
        circle.calculate();
        rectangle.calculate();
    }
}
