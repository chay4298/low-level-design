package deadLock;

import java.util.Arrays;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

class BankAccountWithTryLock {
    private final String name;
    private int balance;
    public final ReentrantLock lock = new ReentrantLock();

    public BankAccountWithTryLock(String name, int balance) {
        this.name = name;
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public synchronized void depositAmount(int depositAmount){
        balance+=depositAmount;
    }

    public synchronized void withdrawAmount(int withdrawalAmount){
        balance-=withdrawalAmount;
    }

    public int getBalance() { return balance; }
}

class TransferTaskWithTryLock {

    public void transferTask(BankAccountWithTryLock a, BankAccountWithTryLock b, int amount) throws InterruptedException {
        boolean acquiredA = false;
        boolean acquiredB = false;
        try {
            acquiredA = a.lock.tryLock(1000, TimeUnit.MILLISECONDS);
            if (acquiredA) {
                System.out.println(Thread.currentThread().getName() +
                        " locked Resource " + a.getName());
                Thread.sleep(50);

                // Artificial delay widens timing window
                try {
                    Thread.sleep(100);
                } catch (InterruptedException ignored) {
                }
                acquiredB = b.lock.tryLock(1000, TimeUnit.MILLISECONDS);
                if (acquiredB) {
                    System.out.println(Thread.currentThread().getName() +
                            " locked Resource " + a.getName());
                    Thread.sleep(50);

                    a.withdrawAmount(amount);
                    b.depositAmount(amount);
                    System.out.println("Transferred " + amount + " from " +
                            a.getName() + " to " + b.getName());
                } else {
                    System.out.println(Thread.currentThread().getName() +
                            " could not lock Resource " + a.getName() +
                            " - backing off");
                }
            } else {
                System.out.println(Thread.currentThread().getName() +
                        " could not lock Resource " + b.getName() +
                        " - backing off");
            }
        } catch (InterruptedException ie) {

        } finally {
            a.lock.unlock();
            b.lock.unlock();
        }
    }
}

public class UsingTryLockExample {
    public static void main(String[] args) {
        TransferTaskWithLockOrdering task = new TransferTaskWithLockOrdering();
        BankAccount b1 = new BankAccount("user-A",1000);
        BankAccount b2 = new BankAccount("user-B",1000);
        Thread t1 = new Thread(()->task.transferTask(b1,b2,100));
        Thread t2 = new Thread(()-> task.transferTask(b2,b1,100));
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException ie){
            System.out.println("exception occured");
        }
    }
}
