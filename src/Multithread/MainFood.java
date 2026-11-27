package Multithread;

public class MainFood {
public static void main(String[] args) {

        Food food = new Food();

        Thread customer = new Thread(() -> food.collectFood());

        Thread chef = new Thread(() -> {

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            food.prepareFood();
        });

        customer.start();
        chef.start();
    }
}


