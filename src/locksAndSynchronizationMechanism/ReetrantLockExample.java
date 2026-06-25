package locksAndSynchronizationMechanism;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;


class TicketBookingSystem{
    private int availableSeats = 1;
    private final ReentrantLock lock = new ReentrantLock();

    public void bookTicket(String user){
        System.out.println("user is trying to book ticket");
        lock.lock();
        try {
            if(availableSeats>0){
                System.out.println(user+ "successfully booked the ticket.");
                availableSeats--;
            } else {
                System.out.println(user+"unable to book ticket. No seats available");
            }

        } finally {
            System.out.println("releasing the lock");
            lock.unlock();
        }
    }
}

public class ReetrantLockExample {
    public static void main(String[] args) {
        TicketBookingSystem ticketBookingSystem = new TicketBookingSystem();
        Thread user1 = new Thread(() -> ticketBookingSystem.bookTicket("User 1"));
        Thread user2 = new Thread(() -> ticketBookingSystem.bookTicket("User 2"));

        // Start both threads
        user1.start();
        user2.start();

        // Wait for both threads to finish
        try {
            user1.join();
            user2.join();
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted: " + e.getMessage());
        }
    }
}
