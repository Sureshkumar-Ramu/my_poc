package org.example.Threads;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

public class CompletableThreads {

    public static void main(String... aggs) throws ExecutionException, InterruptedException {

        ExecutorService executorService= Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());
        CompletableFuture<String> hello= CompletableFuture.supplyAsync(()->sayHello(),executorService);
        CompletableFuture<String> welcome=hello.thenCompose((a)-> CompletableFuture.supplyAsync(()->sayWelcome(),executorService));
        System.out.println(hello.get());
        System.out.println(welcome.get());

        List<Integer> list=new ArrayList<>(List.of(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17));

        List<CompletableFuture<Integer>> listResult=list.parallelStream().map(li->CompletableFuture.supplyAsync(()->calculate(li),executorService)).collect(Collectors.toList());

        listResult.stream().forEach(i-> {
            try {
                System.out.println("Output:"+i.get());
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } catch (ExecutionException e) {
                throw new RuntimeException(e);
            }
        });
    }

    public static Integer calculate(int input){
        System.out.println("Input: "+input);
        return input+1;
    }

    public static String sayHello(){
        return "Hello";
    }

    public static String sayWelcome(){
        return "Welcome";
    }
}
