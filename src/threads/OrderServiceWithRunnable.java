package threads;

class EmailThreadRunnable implements Runnable  {
    public void run() {
        try{
            Thread.sleep(3000); // Delay of 3 seconds
            System.out.println("Email Sent!");
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

class SMSThreadRunnable implements Runnable {
    public void run() {
        try{
            Thread.sleep(2000); // Delay of 3 seconds
            System.out.println("SMS Sent!");
//            throw new InterruptedException();
        }
        catch (InterruptedException e) {
            e.printStackTrace();
            System.out.println("exception occurred");
        }
    }
}

public class OrderServiceWithRunnable {
    public static void main(String[] args) {
        // Initiating the order processing by calling the OrderService main method
        Thread smsThread = new Thread(new SMSThreadRunnable());
        Thread emailThread = new Thread(new EmailThreadRunnable());
        System.out.println("Tasks Started....");
        smsThread.start();
        System.out.println("sms task on going");
        emailThread.start();
        System.out.println("email task on going");
        try {
            smsThread.join();
            emailThread.join();
            System.out.println("Tasks execution done!!");
        } catch (InterruptedException e) {
            System.out.println("Interrupted Exception Occurred");
        }
    }
}
