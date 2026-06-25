package locksAndSynchronizationMechanism;

import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;


class StockPrice {
    private double price = 100.0;
    private final ReadWriteLock lock = new ReentrantReadWriteLock();

    public void updateStockPrice(double newPrice) {
        System.out.println("updating stock price");
        lock.writeLock().lock();
        try {
            System.out.println(Thread.currentThread().getName()+" updating stock price to : "+ newPrice);
            price = newPrice;
        } finally {
            lock.writeLock().unlock();
        }
    }

    public void readStockPrice() {
        System.out.println("reading stock price");
        lock.readLock().lock();
        try {
            System.out.println(Thread.currentThread().getName()+" reading stock price-"+price);

        } finally {
            lock.readLock().unlock();
        }
    }
}
public class ReadWriteLockExample {
    public static void main(String[] args) {
        StockPrice stockPrice = new StockPrice();
        Thread t1 = new Thread(()-> stockPrice.updateStockPrice(80));
        Thread t2 = new Thread(()-> stockPrice.readStockPrice());
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException interruptedException) {
            System.out.println("Exception Occurred");
        }
    }

}
