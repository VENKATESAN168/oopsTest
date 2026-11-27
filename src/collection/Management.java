package collection;

import java.util.*;

class Patient {
    int id;
    String name;
    String phone;
    int priority;

    Patient(int id, String name, String phone, int priority) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.priority = priority;
    }

    public String toString() {
        return id + " - " + name + " - " + phone;
    }
}

public class Management {
 
    public static void main(String[] args) {

        // 1. ArrayList
        ArrayList<Patient> patients = new ArrayList<>();

        Patient p1 = new Patient(103, "Arun", "9876543210", 2);
        Patient p2 = new Patient(101, "Bala", "9876543211", 1);
        Patient p3 = new Patient(102, "Kumar", "9876543212", 3);

        patients.add(p1);
        patients.add(p2);
        patients.add(p3);

        System.out.println("ArrayList: " + patients);

        Deque<String> waiting = new ArrayDeque<>();
        waiting.addLast("Arun");
        waiting.addLast("Bala");
        waiting.addFirst("Kumar");

        System.out.println("Deque: " + waiting);
        HashMap<Integer, Patient> patientMap = new HashMap<>();
        for (Patient p : patients) {
            patientMap.put(p.id, p);
        }
        System.out.println("HashMap: " + patientMap);
        PriorityQueue<Patient> emergency =
            new PriorityQueue<>(
                Comparator.comparingInt(p -> p.priority)
            );

        emergency.addAll(patients);
        System.out.println("Emergency Priority:");
        while (!emergency.isEmpty()) {
            System.out.println(emergency.poll());
        }

        // 5. HashSet
        HashSet<String> contacts = new HashSet<>();
        for (Patient p : patients) {
            contacts.add(p.phone);
        }
        System.out.println("Unique Contacts: " + contacts);

        Stack<Patient> history = new Stack<>();
        history.push(p1);
        history.push(p2);
        history.push(p3);
   System.out.println("Recently Visited: " + history.peek());
        TreeSet<Integer> patientIds = new TreeSet<>();
        for (Patient p : patients) {
            patientIds.add(p.id);
        }
        System.out.println("Sorted Patient IDs: " + patientIds);
        TreeMap<Integer, Patient> sortedPatients = new TreeMap<>();
        sortedPatients.putAll(patientMap);

        System.out.println("Sorted Patient Records: " + sortedPatients);
    }
}


