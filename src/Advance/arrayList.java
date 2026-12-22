package Advance;


import java.util.ArrayList;

public class arrayList {

    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();

        // Add students
        students.add("Dara");
        students.add("Sokha");
        students.add("Vanna");
        students.add("Bopha");

        // Display all students
        System.out.println("Student List:");

        for (String student : students) {
            System.out.println(student);
        }

        // Remove student
        students.remove("Sokha");

        // Display total students
        System.out.println("Total: " + students.size());

        // Access student by index
        System.out.println("Index(1) of Student: " + students.get(1));
        System.out.println("First Student: " + students.getFirst());
        System.out.println("Last Student: " + students.getLast());
    }
}

