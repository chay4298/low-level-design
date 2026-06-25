package threadPools;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CachedThreadPoolExample {
    public static final ExecutorService executor = Executors.newCachedThreadPool();

    public static void sendEmail(String recipient) {
        System.out.println("sending Email to:" + recipient + " on " + Thread.currentThread().getName());
        executor.execute(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println("email sent to " + recipient);
        });
    }

    public static void main(String[] args) {
        for (int i = 1; i <= 25; i++) {
            sendEmail("user" + i + "@gmail.com");
        }
        executor.shutdown();
    }

}
