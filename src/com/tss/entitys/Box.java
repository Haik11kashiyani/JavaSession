package com.tss.entitys;

public class Box {
    private double depth;
    private double weight;
    private double height;
    public Box(double depth,double weight ,double height){
        this.height=height;
        this.depth=depth;
        this.weight=weight;

    }

    public double getDepth() {
        return depth;
    }

    public double getHeight() {
        return height;
    }

    public double getWeight() {
        return weight;
    }

    public void setDepth(double depth) {
        this.depth = depth;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }
    public void show(){
        System.out.println("inside Box class");
    }
}
