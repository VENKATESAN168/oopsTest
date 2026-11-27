package Multithread;

public class MainCompany {
	public static void main(String args[])
	{
		

        Company company = new Company();

        Thread producer = new Thread(
            () -> company.produce()
        );

        Thread c1 = new Thread(
            () -> company.consume("Consumer 1")
        );

        Thread c2 = new Thread(
            () -> company.consume("Consumer 2")
        );

        Thread c3 = new Thread(
            () -> company.consume("Consumer 3")
        );

        c1.start();
        c2.start();
        c3.start();

        producer.start();
    }
}


