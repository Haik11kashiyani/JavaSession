package com.tss.TreatExecutorService;
import java.util.concurrent.Callable;

public class Thread2 implements Callable<Double> {
    @Override
    public Double call() throws Exception {
        return Math.random()*10;
    }
}
