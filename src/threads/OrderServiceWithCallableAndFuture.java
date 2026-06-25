package threads;


import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

class EmailThreadCallable implements Callable<String>  {
    @Override
    public String call() throws Exception {
            Thread.sleep(2000); // Delay of 3 seconds
            return "Email Sent!";
//            throw new InterruptedException();
    }
}

class SMSThreadCallable implements Callable<String> {

    @Override
    public String call() throws Exception {
            Thread.sleep(2000); // Delay of 3 seconds
           return "SMS Sent!";
//            throw new InterruptedException();

    }
}

public class OrderServiceWithCallableAndFuture {
    public static void main(String[] args) {
        // Initiating the order processing by calling the OrderService main method
        FutureTask smsThreadRunnable = new FutureTask<>(new SMSThreadCallable());
        FutureTask emailThreadRunnable = new FutureTask<>(new EmailThreadCallable());
        Thread smsThread = new Thread(smsThreadRunnable);
        Thread emailThread = new Thread(emailThreadRunnable);
        System.out.println("Tasks Started....");
        smsThread.start();
        System.out.println("sms task on going");
        emailThread.start();
        System.out.println("email task on going");
        try {
            System.out.println((String)smsThreadRunnable.get());
            System.out.println(emailThreadRunnable.get());
            System.out.println("Tasks execution done!!");
        } catch (InterruptedException | ExecutionException e) {
            System.out.println("Interrupted Exception Occurred");
        }
    }
}
