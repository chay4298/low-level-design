package deadLock;

import java.util.Arrays;
import java.util.Comparator;

class BankAccountWithLockOrdering {
    private final String name;
    private int balance;

    public BankAccountWithLockOrdering(String name, int balance) {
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

class TransferTaskWithLockOrdering {
    public void transferTask(BankAccount a, BankAccount b, int amount) {
        BankAccount[] locks = new BankAccount[]{a,b};
        Arrays.sort(locks, Comparator.comparing(BankAccount::getName));
        synchronized (locks[0]){
            System.out.println(Thread.currentThread().getName() +
                    " locked " + a.getName());

            // Artificial delay widens timing window
            try { Thread.sleep(100); } catch (InterruptedException ignored) {}
            synchronized (locks[1]) {
                System.out.println(Thread.currentThread().getName() +
                        " locked " + b.getName());
                a.withdrawAmount(amount);
                b.depositAmount(amount);
                System.out.println("Transferred " + amount + " from " +
                        a.getName() + " to " + b.getName());
            }
        }
    }
}
public class LockOrderingExample {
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
