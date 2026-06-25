package producerConsumerProblem;


class CoffeeMachine {
    private boolean isCoffeeReady = false;
    public synchronized void makeCoffee() throws InterruptedException {
        //created while loop to avoid spurious wakeup by java threads
        while (isCoffeeReady){
            wait();
        }
        System.out.println("Coffee machine is ready to prepare coffee....");
        Thread.sleep(1000);
        isCoffeeReady = true;
        System.out.println("Coffee is ready to drink....");
        notify();
    }

    public synchronized void drinkCoffee() throws InterruptedException {
        while (!isCoffeeReady){
            wait();
        }
        System.out.println("Coffee picked from coffee machine....");
        Thread.sleep(1000);
        isCoffeeReady = false;
        notify();
    }
}
public class ProducerConsumerExample {
    public static void main(String[] args) {
        CoffeeMachine machine = new CoffeeMachine();
        Thread producer = new Thread(()->{
            while (true){
                try {
                    machine.makeCoffee();
                } catch (InterruptedException ie){
                    System.out.println("Exception Occured");
                }
        }
        });

        Thread consumer = new Thread(()->{
            while (true){
                try {
                    machine.drinkCoffee();
                } catch (InterruptedException ie){
                    System.out.println("Exception Occured");
                }
            }
        });

        producer.start();
        consumer.start();
    }
}
