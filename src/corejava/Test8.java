package corejava;

public class Test8 {
	    public static void main(String[] args) {

	        int arr[] = {10, 50, 30, 80, 40};

	        int largest = Integer.MIN_VALUE;
	        int second = Integer.MIN_VALUE;

	        for (int i = 0; i < arr.length; i++) {

	            if (arr[i] > largest) {
	                second = largest;
	                largest = arr[i];
	            }
	            else if (arr[i] > second && arr[i] != largest) {
	                second = arr[i];
	            }
	        }

	        System.out.println("Second Largest: " + second);
	    }
}
