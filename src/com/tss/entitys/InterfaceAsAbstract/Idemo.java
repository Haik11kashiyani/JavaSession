package com.tss.entitys.InterfaceAsAbstract;

public interface Idemo {
    void show();
    default void s1(){

    }
    private void s2()
    {
//        for some modual or readuse the code in the default s1 method;
    }
    static void s3()
    {
//        since this is the static and the properity of the interface obj cant use it;
    }
}

