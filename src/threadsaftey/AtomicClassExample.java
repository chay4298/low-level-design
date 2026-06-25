package threadsaftey;


import java.util.concurrent.atomic.AtomicInteger;

class AtomicIntegerMethod {
    private AtomicInteger count= new AtomicInteger(0);

    public void increment() {
        int prev,next;
        do{
             prev = count.get();
             next = prev+1;
        } while (!count.compareAndSet(prev,next));
    }

    public int getCount(){
        return count.get();
    }
}
public class AtomicClassExample {
    public static void main(String[] args) throws InterruptedException {
        AtomicIntegerMethod counter = new AtomicIntegerMethod();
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
