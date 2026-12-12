package corejava;

public class Test12 {
	@FunctionalInterface
	interface Greeting {

	    void message();
	}
 public static void main(String[] args) {
          Greeting g = () -> {
	            System.out.println("hello, hi!");
	        };

	        g.message();
	    }
}
