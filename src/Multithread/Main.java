package Multithread;

public class Main 
{
	
	    public static void main(String[] args) {

	        Exam exam = new Exam();

	        Thread s1 = new Thread(
	            () -> exam.getResult("Student 1")
	        );

	        Thread s2 = new Thread(
	            () -> exam.getResult("Student 2")
	        );

	        Thread s3 = new Thread(
	            () -> exam.getResult("Student 3")
	        );

	        s1.start();
	        s2.start();
	        s3.start();

	        try {
	            Thread.sleep(2000);
	        } catch (InterruptedException e) {
	            System.out.println(e);
	        }

	        exam.publishResult();
	    }


	}



