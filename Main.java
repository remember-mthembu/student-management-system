import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;

    Student(String name) {
        this.name = name;
    }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("1. Add Student");
            System.out.println("2. Show Students");
            System.out.println("3. Delete Student");
            System.out.println("4. Exit");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.print("Enter name: ");
                String name = scanner.nextLine();
                students.add(new Student(name));
            } else if (choice == 2) {
                for (Student s : students) {
                    System.out.println(s.name);
                }
            } else if (choice == 3) {
                System.out.print("Enter name to delete: ");
                String name = scanner.nextLine();
                students.removeIf(s -> s.name.equals(name));
            } else if (choice == 4) {
                break;
            }
        }
    }
}
