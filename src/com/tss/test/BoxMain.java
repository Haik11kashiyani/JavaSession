package com.tss.test;

import com.tss.entitys.Box;
import com.tss.entitys.BoxSize;

public class BoxMain {
    public static void main(String[] args) {
        Box box1=new BoxSize(10,20,30,40);
        box1.show();
        BoxSize box2 =new BoxSize(10,20,30,40);
        box2.show();
        Box box3 =new Box(10,20,30);
        box3.show();
    }
}
