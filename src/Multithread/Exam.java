package Multithread;

public class Exam {

    boolean resultPublished = false;

    synchronized void getResult(String name) {

        while (!resultPublished) {

            try {
                System.out.println(name + " is waiting for result");

                wait();

            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }

        System.out.println(name + " received the result");
    }

    synchronized void publishResult() {

        System.out.println("Teacher is preparing results");

        resultPublished = true;

        System.out.println("Teacher published the results");

        notifyAll();
    }
}

