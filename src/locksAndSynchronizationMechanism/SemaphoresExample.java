package locksAndSynchronizationMechanism;

import java.util.concurrent.Semaphore;

class NetflixAccount {
    private final Semaphore deviceSlots;

    NetflixAccount(int deviceCount) {
        this.deviceSlots = new Semaphore(deviceCount);
    }

    public boolean login(String user) {
        System.out.println("user trying to login");
        if(deviceSlots.tryAcquire()){
            System.out.println(user+" logged in successfully...");
            return true;
        } else {
            System.out.println(user + " denied login - too many devices.");
            return false;
        }
    }

    public void logout(String user) {
        System.out.println(user + " logging out.");
        deviceSlots.release();  // release permit for next device
    }
}

public class SemaphoresExample {
    public static void main(String[] args) throws InterruptedException {
        NetflixAccount netflixAccount = new NetflixAccount(2);
        Thread t1 = new Thread(()-> trySession(netflixAccount,"user-A"));
        Thread t2 = new Thread(()-> trySession(netflixAccount,"user-B"));
        Thread t3 = new Thread(()-> trySession(netflixAccount,"user-C"));
        t1.start();
        t2.start();
        Thread.sleep(1000);
        t3.start();
        t1.join();
        t2.join();
        t3.join();
    }

    private static void trySession(NetflixAccount acc, String name) {
        try {
            if (acc.login(name)) {
                Thread.sleep(500);  // simulate watching a video
                acc.logout(name);
            }
        } catch (InterruptedException ignored) { }
    }

}
