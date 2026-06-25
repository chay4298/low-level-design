package threadsaftey;


class PurchaseCounterSynchronizedBlock {
    private int count=0;

    public void increment() {
        //synchronized block
        synchronized (this){
            count++;
        }
    }

    public int getCount(){
        return count;
    }
}
public class SynchronizedBlockExample {
    public static void main(String[] args) throws InterruptedException {
        PurchaseCounterSynchronizedBlock counter = new PurchaseCounterSynchronizedBlock();
        Runnable task = () -> {
            for (int i=0;i<1000;i++){
                counter.increment();
            }
        };
        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("count: "+ counter.getCount());
        //not return 2000 every time
    }
}
