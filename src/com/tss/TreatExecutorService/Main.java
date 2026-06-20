package com.tss.TreatExecutorService;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) throws ExecutionException, InterruptedException {


    Thread2 thread=new Thread2();

    ExecutorService executorService= Executors.newCachedThreadPool();
    ExecutorService executorService1= Executors.newSingleThreadExecutor();
    ExecutorService executorService2= Executors.newFixedThreadPool(5);
    List<Double> futures =new ArrayList<>();
        List<Future<Double>> future=new ArrayList<>();
    for (int i=0;i<10;i++){
        futures.add(executorService.submit(new Thread2()).get());
        System.out.println(futures.get(i));
//        executorService.execute(new myThread());
    }
        System.out.println("------------------------------------------------------------------");
        for (int i=0;i<10;i++){

            future.add(executorService2.submit(new Thread2()));
            System.out.println(future);
            executorService1.execute(new myThread());
        }
        System.out.println("------------------------------------------------------------------");
        for (int i=0;i<10;i++){

            executorService2.execute(new myThread());
        }
        executorService1.shutdown();
        executorService.shutdown();
        executorService2.shutdown();
    }
}
