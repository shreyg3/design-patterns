package multithreading;

import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public class ExecutorService {

    // volatile doesn't need to be added here
    static int  index =0;

    public static void main(String[] args) {
        AtomicInteger count = new AtomicInteger();
        try (var executorService = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 1; i <= 100; i++) {
                // System.out.println(Thread.currentThread().threadId() + "Thread Number " + finalI));
                executorService.submit(ExecutorService::increaseCount);
                count.getAndIncrement();
            }

        }
        System.out.println("Total Executed Threads : " +count.get());
    }

    public static synchronized void increaseCount() {
        System.out.println("Increasing Count :" + index++);
    }
}
