package collection2;
	import java.util.ArrayList;

	public class ArrayDynam {
	    public static void main(String[] args) {

	        ArrayList<String> students = new ArrayList<>();

	        students.add("Arun");
	        students.add("Bala");
	        students.add("Kumar");
	        students.add("Vijay");
	        students.add("Ravi");

	        for (int i = 0; i < students.size(); i++) {
	            System.out.println(students.get(i));
	       }
	      // System.out.println(students);
	    }
	}

