package locksAndSynchronizationMechanism;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

class TicketBookingSystemWithTryLockParameters {
    private int availableTickets = 1;
    private final ReentrantLock reentrantLock = new ReentrantLock();
    public void bookticket(String user) {
        System.out.println(user+" is booking the ticket");
        boolean lockAcquired =false;
        try {
            lockAcquired = reentrantLock.tryLock(2, TimeUnit.SECONDS);
            if(lockAcquired){
                System.out.println(user+" acquired Lock");
                if(availableTickets>0){
//                    Thread.sleep(10000);
                    System.out.println(user+" successfully booked ticket");
                    availableTickets--;
//                    Thread.sleep(10000);
                } else {
                    System.out.println(user+ " unable to book Tickets");
                    Thread.sleep(3000);
                }
            } else {
                System.out.println(user+" cannot acquire lock");
            }
        } catch (InterruptedException interruptedException){}
          finally {
            if(lockAcquired){
                System.out.println(user + " is releasing the lock.");
                reentrantLock.unlock();
            }
        }


    }
}

public class ReetrantLockWithParametersExample {
    public static void main(String[] args) {
        TicketBookingSystemWithTryLockParameters booking = new TicketBookingSystemWithTryLockParameters();

        // first user attempts booking immediately
        Thread user1 = new Thread(() -> booking.bookticket("User 1"));

        // second user arrives 500 ms later and may time-out
        Thread user2 = new Thread(() -> {
            try { Thread.sleep(500); } catch (InterruptedException ignored) {}
            booking.bookticket("User 2");
        });

        user1.start();
        user2.start();

        try {
            user1.join();
            user2.join();
        } catch (InterruptedException interruptedException){
            System.out.println("Exception occured");
        }

    }
}

