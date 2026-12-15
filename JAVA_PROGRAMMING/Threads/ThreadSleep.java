class MyTask extends Thread {

    public void run() {

        for(int i = 1; i <= 5; i++) {

            System.out.println(
                Thread.currentThread().getName() + " : " + i
            );

            try {
                Thread.sleep(1000);
            }
            catch(InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}

public class ThreadSleep {

    public static void main(String args[]) {

        Thread t1 = new Thread(new MyTask(), "Thread1");

        Thread t2 = new Thread(new MyTask(), "Thread2");

        t1.start();
        t2.start();
    }
}