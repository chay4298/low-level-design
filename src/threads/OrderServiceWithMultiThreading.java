package threads;

    class EmailThread extends Thread {
        public void run() {
            try{
                Thread.sleep(3000); // Delay of 3 seconds
                System.out.println("Email Sent!");
            }
            catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    class SMSThread extends Thread {
        public void run() {
            try{
                Thread.sleep(2000); // Delay of 3 seconds
                System.out.println("SMS Sent!");
            }
            catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    class OrderServiceWithMultiThreading {

        public static void main(String[] args) {
            // Initiating the order processing by calling the OrderService main method
            SMSThread smsThread = new SMSThread();
            EmailThread emailThread = new EmailThread();
            System.out.println("Tasks Started....");
            smsThread.start();
            System.out.println("sms task on going");
            emailThread.start();
            System.out.println("email task on going");
            try {
                smsThread.join();
                emailThread.join();
                System.out.println("Tasks execution done!!");
            } catch (InterruptedException e) {
                System.out.println("Interrupted Exception Occurred");
            }
        }
    }
