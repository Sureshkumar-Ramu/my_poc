package org.example.Threads;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class ThreadsExamples implements Callable<String>, Runnable {

    public static void main(String... arg) {
        try {
            ThreadsExamples val=new ThreadsExamples();
        ExecutorService ex= Executors.newSingleThreadExecutor();
        Future<String> fu= ex.submit((Callable<String>) val);

        Thread th=new Thread((Runnable) val);
        th.start();

        System.out.println("Callable Result:"+fu.get());

        int availableProcessor = Runtime.getRuntime().availableProcessors();

        System.out.println("Available Core:" + availableProcessor + "Thread Name:" + Thread.currentThread().getName());

        ForkJoinPool pool = new ForkJoinPool(availableProcessor);
            /*pool.submit(() -> {
                IntStream.range(1, 30).parallel().forEach(i -> {
                    System.out.println("Value: " + i + " Current Thread Name:" + Thread.currentThread().getName());
                });

            }).get();*/


            List<Integer> intList=new ArrayList<>(List.of(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17));

            intList.parallelStream().forEach(i->{
                System.out.println("Value: "+i+" Current Thread Name:"+Thread.currentThread().getName());
            });

            ExecutorService exser=Executors.newSingleThreadExecutor();
            Future<Integer> excep=exser.submit(()->{
                try{
                    return 5/0;
                }catch (Exception e){
                    System.out.println("Arithmetic Exception");
                }
                return 0;
            });
            excep.get();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }



    }

    @Override
    public String call() throws Exception {
        return "Welcome";
    }

    @Override
    public void run() {
        System.out.println("Runnable Result:"+Thread.currentThread().getName());
    }
}
