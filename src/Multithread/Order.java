package Multithread;


class Order extends Thread {

    public void run() {

        System.out.println("Order processing started");

        try {

            System.out.println("Order is processing");

            Thread.sleep(2000);

            System.out.println("Order processing continued");

        } catch (InterruptedException e) {

            System.out.println(e);
        }

        System.out.println("Order completed");
    }
}

	


