package Multithread;

public class MainOrder {

    public static void main(String[] args) {

        Order t = new Order();
        System.out.println("State: " + t.getState());

        t.start();

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("State: " + t.getState());

        try {
            t.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("State: " + t.getState());
    }
}
