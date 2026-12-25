package com.kolli.practice.concurrency;
import java.util.*;
import java.util.concurrent.*;
public class ConcurrencyExamples {
    public List<Integer> squaresInParallel(List<Integer> in) throws Exception {
        ExecutorService pool=Executors.newFixedThreadPool(4);
        try{ List<Future<Integer>> fs=new ArrayList<Future<Integer>>();
            for(final Integer n:in) fs.add(pool.submit(new Callable<Integer>(){ public Integer call(){ return n*n; } }));
            List<Integer> out=new ArrayList<Integer>(); for(Future<Integer> f:fs) out.add(f.get()); return out;
        } finally { pool.shutdown(); }
    }
    public CompletableFuture<String> greetAsync(final String name){
        return CompletableFuture.supplyAsync(new java.util.function.Supplier<String>(){ public String get(){ return "Hello, "+name; } });
    }
    public int countWithLatch(final int threads) throws Exception {
        final CountDownLatch latch=new CountDownLatch(threads); final java.util.concurrent.atomic.AtomicInteger c=new java.util.concurrent.atomic.AtomicInteger();
        ExecutorService pool=Executors.newFixedThreadPool(threads);
        for(int i=0;i<threads;i++) pool.submit(new Runnable(){ public void run(){ c.incrementAndGet(); latch.countDown(); } });
        latch.await(5,TimeUnit.SECONDS); pool.shutdown(); return c.get();
    }
}
