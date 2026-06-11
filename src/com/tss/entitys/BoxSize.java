package com.tss.entitys;

public class BoxSize extends Box{
    protected double size;

    public BoxSize(double size,double height ,double weight,double depth){
        super(height,weight,depth);
        this.size=size;
    }
    public double getSize() {
        return size;
    }
    public void setSize(double size)
    {
        this.size=size;
    }

    public String toString() {
        return "weight : "+getWeight()+"height :"+getHeight()+
        "depth :"+getDepth()+"size :"+size+" ";
    }
    public void show(){
        System.out.println("inside from the Box size child");

    }
}
