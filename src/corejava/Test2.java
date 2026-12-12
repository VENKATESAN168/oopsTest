package corejava;
import java.util.Scanner;
public class Test2 {
	public static void main(String args[])
	{
      Scanner a=new Scanner(System.in);
      int b=a.nextInt();
      System.out.println("enter the number:" +b);
      if (b % 400 == 0 ||(b % 4 == 0 && b % 100 != 0)) 
      {
    	  System.out.println("this is a leap year:"+b);
      }
     
      else
      {
    	  System.out.println("this is not a leap year:"+b);
      }
	} 
}
