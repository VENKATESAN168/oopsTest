package corejava;

public class Test4 {
   public static void main(String args[])
   {
	   int a=10;

       for (int i = 1; i <= a; i++) {
           if (i == 3) {
               continue;
           }
           System.out.println("continue:"+i);
       }

	   for(int i=0;i<=a;i++)
	   {
		   if(i==5)
		   {
			  break; 
		   }
		  System.out.println("break:"+i);
	   }
   }
}
