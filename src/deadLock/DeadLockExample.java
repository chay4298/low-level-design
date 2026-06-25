package deadLock;

class BankAccount {
    private final String name;
    private int balance;

    public BankAccount(String name, int balance) {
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

class TransferTask implements Runnable {

    private final BankAccount from;
    private final BankAccount to;
    private final int amount;

    public TransferTask(BankAccount from, BankAccount to, int amount) {
        this.from = from; this.to = to; this.amount = amount;
    }

    @Override
    public void run() {
        synchronized (from){
            System.out.println(Thread.currentThread().getName() +
                    " locked " + from.getName());

            // Artificial delay widens timing window
            try { Thread.sleep(100); } catch (InterruptedException ignored) {}
            synchronized (to) {
                System.out.println(Thread.currentThread().getName() +
                        " locked " + to.getName());
                from.withdrawAmount(amount);
                to.depositAmount(amount);
                System.out.println("Transferred " + amount + " from " +
                        from.getName() + " to " + to.getName());
            }
        }
    }
}

public class DeadLockExample {
    public static void main(String[] args) throws InterruptedException {
        BankAccount userA = new BankAccount("USER-A",1000);
        BankAccount userB = new BankAccount("USER-B",1000);
        Thread t1 = new Thread(new TransferTask(userA,userB,100),"T1");
        Thread t2 = new Thread(new TransferTask(userB,userA,200),"T2");
        t1.start();
        t2.start();
        t1.join();
        t2.join();

        // This line is never reached - deadlock occurred
        System.out.println("Both threads finished execution.");
    }
}
