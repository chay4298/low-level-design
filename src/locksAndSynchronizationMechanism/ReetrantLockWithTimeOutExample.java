package locksAndSynchronizationMechanism;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;


class ReetrantLockWithTimeOut {
    private ReentrantLock lock = new ReentrantLock();
    private final ScheduledExecutorService scheduledExecutorService = Executors.newSingleThreadScheduledExecutor();
    private volatile boolean isLocked = false;

    public boolean tryLockWithExpiry(long timeOutMillis){
        boolean acquired = lock.tryLock();
        if(acquired){
            isLocked = true;
            scheduledExecutorService.schedule(()->{
                if(isLocked) {
                    System.out.println("Releasing lock safely after timeout");
                    isLocked=false;
                }
            },timeOutMillis, TimeUnit.MILLISECONDS);
        }
        return acquired;
    }

    public void unlockSafely(){
        if(lock.isHeldByCurrentThread() || isLocked){
            isLocked = false;
            if(lock.isHeldByCurrentThread()){
                lock.unlock();
                System.out.println("Lock Released");
            }
        }
    }

    public void shutdown() {
        scheduledExecutorService.shutdown();
    }
}


class ReetrantWithTimeoutExample {

    public static void main(String[] args) {
        ReetrantLockWithTimeOut reetrantLockWithTimeOut = new ReetrantLockWithTimeOut();

        Thread idleUser = new Thread(()->{
                if(reetrantLockWithTimeOut.tryLockWithExpiry(3000)){
                    System.out.println("IdleUser AcquiredLock.Going to idle state");
                    try {
                        Thread.sleep(5000);
                    } catch (InterruptedException interruptedException){}
                    reetrantLockWithTimeOut.unlockSafely();
                }

        },"idleUser");

        Thread activeUser = new Thread(()->{
            try {
                Thread.sleep(1000);
            } catch (InterruptedException interruptedException){}
            while (true){
                if(reetrantLockWithTimeOut.tryLockWithExpiry(3000)){
                    System.out.println("Active user booked");
                    reetrantLockWithTimeOut.unlockSafely();
                    break;
                } else {
                    System.out.println("ActiveUser still waiting...");
                    try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
                }
            }
        },"activeUser");

        idleUser.start();
        activeUser.start();

        try {
            idleUser.join();
            activeUser.join();
        } catch (InterruptedException interruptedException){}
        reetrantLockWithTimeOut.shutdown();
    }

}
