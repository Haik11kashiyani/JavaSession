package com.tss.entitys.InterfaceAsAbstract;

public class userIdemo implements Idemo {
    // since we need to make it public  we cant make it like downgrad access  void show()
    public void show()
    {
//        implimentation of the userIdemo;
    }

    @Override
    public void s1() {

        System.out.println("making it the overrite of the default" +
                " methods of inteface but incressing the access and that is " +
                "posible downgrad is not");

    }

    Idemo idemo = new Idemo() {
        @Override
        public void show() {
//        s2();    not even posible outside and inside hears as well
        }

//        private void s2() {
//            since we can use the private method nor the override couse its private
//        }
//        Idemo.s3(); static method but not acesseable here as well with the refrace of it.
    };


}