package collection2;
	import java.util.HashMap;
	import java.util.Map;
	public class EmpDetails {
	    public static void main(String[] args) {

	        HashMap<Integer, String> employee = new HashMap<>();

	        employee.put(101, "Arun");
	        employee.put(102, "Bala");
	        employee.put(103, "Kumar");
	        employee.put(104, "Vijay");

	        for (Map.Entry<Integer, String> entry : employee.entrySet()) {

	            System.out.println("Employee ID: " + entry.getKey());
	            System.out.println("Employee Name: " + entry.getValue());
	        }
	    }
	}

