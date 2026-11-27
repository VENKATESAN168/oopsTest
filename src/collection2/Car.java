package collection2;

public class Car {
	    String carName = "BMW";

	    class Engine {
	        String engineType = "Petrol";

	        void display() {
	            System.out.println("Car Name: " + carName);
	            System.out.println("Engine Type: " + engineType);
	        }
	    }

	    public static void main(String[] args) {
	        Car c = new Car();

	        Car.Engine e = c.new Engine();

	        e.display();
	    }
	}

