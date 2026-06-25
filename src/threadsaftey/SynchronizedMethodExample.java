package threadsaftey;


class PurchaseCounterSynchronizedMethod {
    private int count=0;

    //synchronized method
    public synchronized void increment() {
        count++;
    }

    public int getCount(){
        return count;
    }
}
public class SynchronizedMethodExample {
    public static void main(String[] args) throws InterruptedException {
        PurchaseCounterSynchronizedMethod counter = new PurchaseCounterSynchronizedMethod();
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
