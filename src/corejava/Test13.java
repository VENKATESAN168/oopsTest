package corejava;

import java.util.Scanner;

public class Test13 {
	  public static void main(String[] args) {
	        Scanner c = new Scanner(System.in);
	        System.out.print("Enter first number: ");
	        int a = c.nextInt();
	        System.out.print("Enter second number: ");
	        int b = c.nextInt();
	        try {
	            int result = a / b;
	            System.out.println("Result: " + result);
	        }
	        catch (ArithmeticException e) {
	            System.out.println("Cannot divide by zero!");
	        }
	        c.close();
	   }
}
