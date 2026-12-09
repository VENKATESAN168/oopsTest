package String;

public class Deadlock {
    static Object resource1 = new Object();
    static Object resource2 = new Object();
    public static void main(String[] args) {
         Thread t1 = new Thread(() -> {
        	 synchronized (resource1) {
                System.out.println("Thread 1 : locked 1");
                try {
                    Thread.sleep(100);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                synchronized (resource2) {
                    System.out.println("Thread 1 : locked 2");
                }
            }
        });
        Thread t2 = new Thread(() -> {
            synchronized (resource2) {
                System.out.println("Thread 2 : locked 2");
                try {
                    Thread.sleep(100);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                synchronized (resource1) {
                    System.out.println("Thread 2 : locked 1");
                }
            }
        });

        t1.start();
        t2.start();
    }
}


