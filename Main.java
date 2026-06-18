import java.util.*;
import java.io.*;

public class Main {

    static Student[] students = new Student[100];
    static int count = 0;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        loadFromFile();

        do {

            System.out.println("1 Add Student");
            System.out.println("2 Search Student");
            System.out.println("3 Update Student");
            System.out.println("4 Delete Student");
            System.out.println("5 Display All");
            System.out.println("6 Save to File");
            System.out.println("0 Exit");
            choice = sc.nextInt();

            if (choice == 1) {

                System.out.print("ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Name: ");
                String name = sc.nextLine();

                System.out.print("Dept: ");
                String dept = sc.nextLine();

                System.out.print("GPA: ");
                double gpa = sc.nextDouble();

                students[count++] = new Student(id, name, dept, gpa);
            }

            else if (choice == 2) {

                System.out.print("ID: ");
                int id = sc.nextInt();

                Student s = search(id);

                if (s != null) s.show();
                else System.out.println("Not found");
            }

            else if (choice == 3) {

                System.out.print("ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                Student s = search(id);

                if (s != null) {

                    System.out.print("New Name: ");
                    s.name = sc.nextLine();

                    System.out.print("New Dept: ");
                    s.department = sc.nextLine();

                    System.out.print("New GPA: ");
                    s.gpa = sc.nextDouble();
                }
            }

            else if (choice == 4) {

                System.out.print("ID: ");
                int id = sc.nextInt();

                delete(id);
            }

            else if (choice == 5) {

                for (int i = 0; i < count; i++) {
                    students[i].show();
                }
            }

            else if (choice == 6) {
                saveToFile();
            }

        } while (choice != 0);
    }


    public static Student search(int id) {

        for (int i = 0; i < count; i++) {
            if (students[i].id == id)
                return students[i];
        }
        return null;
    }


    public static void delete(int id) {

        for (int i = 0; i < count; i++) {

            if (students[i].id == id) {

                for (int j = i; j < count - 1; j++) {
                    students[j] = students[j + 1];
                }

                count--;
                System.out.println("Deleted");
                return;
            }
        }

        System.out.println("Not found");
    }


    public static void saveToFile() {

        try {

            FileWriter fw = new FileWriter("students.txt");

            for (int i = 0; i < count; i++) {
                fw.write(students[i].id + "," +
                        students[i].name + "," +
                        students[i].department + "," +
                        students[i].gpa + "\n");
            }

            fw.close();

            System.out.println("Saved to file");

        } catch (Exception e) {
            System.out.println("Error saving file");
        }
    }


    public static void loadFromFile() {

        try {

            File file = new File("students.txt");

            if (!file.exists()) return;

            Scanner sc = new Scanner(file);

            while (sc.hasNextLine()) {

                String line = sc.nextLine();
                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                String dept = data[2];
                double gpa = Double.parseDouble(data[3]);

                students[count++] = new Student(id, name, dept, gpa);
            }

            sc.close();

        } catch (Exception e) {
            System.out.println("Error loading file");
        }
    }
}