package collection;

import java.util.*;

class Order {
    int orderId;
    int customerId;
    String product;
    int priority;

    Order(int orderId, int customerId, String product, int priority) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.product = product;
        this.priority = priority;
    }

    public String toString() {
        return orderId + " - Customer: " + customerId
                + " - Product: " + product;
    }
}

public class ShoppingManagement {
    public static void main(String[] args) {

        // 1. ArrayList
        ArrayList<Order> orders = new ArrayList<>();

        Order o1 = new Order(103, 501, "Laptop", 2);
        Order o2 = new Order(101, 502, "Mobile", 1);
        Order o3 = new Order(102, 503, "Headphone", 3);

        orders.add(o1);
        orders.add(o2);
        orders.add(o3);

        System.out.println("All Orders: " + orders);

        // 2. Deque
        Deque<String> pending = new ArrayDeque<>();
        pending.addLast("Order 103");
        pending.addLast("Order 101");
        pending.addFirst("Order 102");

        System.out.println("Pending Orders: " + pending);

        // 3. HashMap
        HashMap<Integer, Order> orderMap = new HashMap<>();
        for (Order o : orders) {
            orderMap.put(o.orderId, o);
        }

        System.out.println("Order Details: " + orderMap);

        // 4. PriorityQueue
        PriorityQueue<Order> processing =
            new PriorityQueue<>(
                Comparator.comparingInt(o -> o.priority)
            );

        processing.addAll(orders);

        System.out.println("Order Processing:");
        while (!processing.isEmpty()) {
            System.out.println(processing.poll());
        }

        // 5. HashSet
        HashSet<Integer> customers = new HashSet<>();
        customers.add(o1.customerId);
        customers.add(o2.customerId);
        customers.add(o3.customerId);
        customers.add(o1.customerId);

        System.out.println("Unique Customers: " + customers);

        // 6. Stack
        Stack<Order> cancelled = new Stack<>();
        cancelled.push(o1);
        cancelled.push(o2);

        System.out.println("Recently Cancelled: " + cancelled.peek());

        // 7. TreeSet
        TreeSet<Integer> productIds = new TreeSet<>();
        productIds.add(103);
        productIds.add(101);
        productIds.add(102);

        System.out.println("Sorted Product IDs: " + productIds);

        // 8. TreeMap
        TreeMap<Integer, Order> sortedOrders = new TreeMap<>();
        sortedOrders.putAll(orderMap);

        System.out.println("Sorted Orders: " + sortedOrders);
    }
}


