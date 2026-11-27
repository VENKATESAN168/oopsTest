package collection;
import java.util.*;

class Student {
    int rollNo;
    String name;
    String email;
    int marks;

    Student(int rollNo, String name, String email, int marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.email = email;
        this.marks = marks;
    }

    public String toString() {
        return rollNo + " - " + name + " - " + marks;
    }
}

 class Student5 {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Arun");
        names.add("Bala");
        names.add("Kumar");

        System.out.println("Students: " + names);
        Deque<String> registration = new ArrayDeque<>();
        registration.addLast("Arun");
        registration.addLast("Bala");
        registration.addFirst("Kumar");

        System.out.println("Registration Queue: " + registration);
        Student s1 = new Student(103, "Arun", "arun@gmail.com", 85);
        Student s2 = new Student(101, "Bala", "bala@gmail.com", 95);
        Student s3 = new Student(102, "Kumar", "kumar@gmail.com", 75);
        HashMap<Integer, Student> studentMap = new HashMap<>();
        studentMap.put(s1.rollNo, s1);
        studentMap.put(s2.rollNo, s2);
        studentMap.put(s3.rollNo, s3);

        System.out.println("Student Records: " + studentMap);
        PriorityQueue<Student> ranking =
            new PriorityQueue<>(
                (a, b) -> Integer.compare(b.marks, a.marks)
            );

        ranking.addAll(studentMap.values());

        System.out.println("Student Ranking:");
        while (!ranking.isEmpty()) {
            System.out.println(ranking.poll());
        }

        // 5. HashSet
        HashSet<String> emails = new HashSet<>();
        emails.add(s1.email);
        emails.add(s2.email);
        emails.add(s3.email);
        emails.add(s1.email);

        System.out.println("Unique Emails: " + emails);

        Stack<Student> recent = new Stack<>();
        recent.push(s1);
        recent.push(s2);
        recent.push(s3);

        System.out.println("Recently Entered: " + recent.peek());
        TreeSet<Integer> rollNumbers = new TreeSet<>();
        rollNumbers.add(103);
        rollNumbers.add(101);
        rollNumbers.add(102);

        System.out.println("Sorted Roll Numbers: " + rollNumbers);
        TreeMap<Integer, Student> sortedStudents = new TreeMap<>();
        sortedStudents.putAll(studentMap);

        System.out.println("Sorted Student Records: " + sortedStudents);
    }
}


