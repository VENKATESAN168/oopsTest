package Multithread;

public class Company {
    int product = 0;
    boolean available = false;
    int waitingConsumers = 0;

    synchronized void produce() {

        try {

            // Wait until all consumers are ready
            while (waitingConsumers < 3) {
                wait();
            }

            for (int i = 1; i <= 3; i++) {

                while (available) {
                    wait();
                }

                product = i;
                available = true;

                System.out.println(
                    "Producer created product: " + product
                );

                if (i == 1) {

                    System.out.println("Using notify()");
                    notify();

                } else {

                    System.out.println("Using notifyAll()");
                    notifyAll();
                }

                // Wait until a consumer takes the product
                while (available) {
                    wait();
                }
            }

        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }

    synchronized void consume(String name) {

        try {

            // Wait if product is unavailable
            while (!available) {

                waitingConsumers++;

                System.out.println(
                    name + " is waiting for product"
                );

                notifyAll();

                wait();

                waitingConsumers--;
            }

            System.out.println(
                name + " consumed product: " + product
            );

            available = false;

            // Inform producer that product is consumed
            notifyAll();

        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}
