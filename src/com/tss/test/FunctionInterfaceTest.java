package com.tss.test;

import com.tss.Streams.IF_I_MaxNumber;
import com.tss.Streams.IF_I_Primenumber;
import com.tss.Streams.IFunctionInterface;

import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;


public class FunctionInterfaceTest  {
    IFunctionInterface factorialnumber=(number)->{
        System.out.println("factorial :"+number);

        long factorial = 1;


        for (int i = 1; i <= number; i++) {
            factorial *= i;
        }
        return Math.toIntExact(factorial);
    };

    IF_I_Primenumber primenumber=(numberPrime)->{

        boolean isPrime = true;


        if (numberPrime <= 1) {
            isPrime = false;
        } else {

            for (int i = 2; i <= Math.sqrt(numberPrime); i++) {
                if (numberPrime % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }
        return isPrime;
    };

    IF_I_MaxNumber maxNumber=(numbermax,numbertwo)->{
        if(numbermax>numbertwo)
            return numbermax;
        else
            return numbertwo;
    };

    //function ineterface
//    Function<Integer,Integer> f1 =(number,number)->{ System.out.println("factorial :"+number);
//
//        long factorial = 1;
//
//
//        for (int i = 1; i <= number; i++) {
//            factorial *= i;
//        }
//        return Math.toIntExact(factorial);};
//    BiFunction<Integer,Integer,Integer> bf1;
//    Predicate<>

}
