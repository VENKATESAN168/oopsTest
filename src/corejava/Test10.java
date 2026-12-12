package corejava;

import java.util.ArrayList;
public class Test10 {
	public static void main(String[] args) {
	        ArrayList<String> cities = new ArrayList<>();
	        cities.add("Chennai");
	        cities.add("Coimbatore");
	        cities.add("Madurai");
	        cities.add("Trichy");
	        cities.add("Salem");
	        String search = "Chennai";
	        if (cities.contains(search)) {
	            System.out.println(search + " is present");
	        } else {
	            System.out.println(search + " is not present");
	        }
	    }
	
}
