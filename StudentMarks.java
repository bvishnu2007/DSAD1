
import java.util.*;

public class StudentMarks {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<String, Integer> students = new HashMap<>();

        // Add student marks
        students.put("Vishnu", 85);
        students.put("Rahul", 75);
        students.put("Suresh", 90);
        students.put("Kiran", 45);
        students.put("Arun", 60);

        System.out.println("Student Marks: " + students);

        // Update marks
        students.put("Rahul", 88);

        System.out.println("After Updating Rahul: " + students);

        // Search marks
        String searchName = "Vishnu";

        if (students.containsKey(searchName)) {
            System.out.println(searchName + " Marks: " + students.get(searchName));
        } else {
            System.out.println("Student not found");
        }

        // Find highest marks
        int highest = -1;
        String topper = "";

        for (String name : students.keySet()) {

            if (students.get(name) > highest) {
                highest = students.get(name);
                topper = name;
            }
        }

        System.out.println("Topper: " + topper);
        System.out.println("Highest Marks: " + highest);

        // Calculate average marks
        int total = 0;

        for (int marks : students.values()) {
            total = total + marks;
        }

        double average = (double) total / students.size();

        System.out.println("Average Marks: " + average);

        // Display passed students (40 and above)
        System.out.println("Passed Students:");

        for (String name : students.keySet()) {

            if (students.get(name) >= 40) {
                System.out.println(name + " - " + students.get(name));
            }
        }

        sc.close();
    }
}
