import java.io.*;
import java.util.*;

public class StudentManagement {

    private static final String FILE_NAME = "StudentData.txt";
    private static final List<Student> students = new ArrayList<>();

    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String[] args) {

        readStudentData();
        Scanner sc = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Update Student");
            System.out.println("4. Display Students by Name (Ascending)");
            System.out.println("5. Display Students by GPA (Descending)");
            System.out.println("6. Display All Students");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1 -> addStudent(sc);
                case 2 -> removeStudent(sc);
                case 3 -> updateStudent(sc);
                case 4 -> displayStudentsByName();
                case 5 -> displayStudentsByGPA();
                case 6 -> displayStudents(students);
                case 7 -> {
                    exit = true;
                    System.out.println("Thank you for using SMS.");
                }
                default -> System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }

    // FILE READ 

    private static void readStudentData() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                int id = Integer.parseInt(data[0].trim());
                String name = data[1].trim();
                double gpa = Double.parseDouble(data[2].trim());
                String city = data[3].trim();

                students.add(new Student(id, name, gpa, city, "MAIT"));
            }

            System.out.println("Student data loaded successfully.");

        } catch (FileNotFoundException e) {
            System.out.println("File not found. New file will be created.");
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    // FILE WRITE

    private static void writeStudentData() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Student s : students) {
                bw.write(s.getId() + "," +
                        s.getName() + "," +
                        s.getGpa() + "," +
                        s.getCity());
                bw.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    // ADD 

    private static void addStudent(Scanner sc) {

        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        // Duplicate check
        for (Student s : students) {
            if (s.getId() == id) {
                System.out.println("Student with this ID already exists.");
                return;
            }
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter GPA: ");
        double gpa = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter City: ");
        String city = sc.nextLine();

        students.add(new Student(id, name, gpa, city, "MAIT"));
        writeStudentData();

        System.out.println("Student added successfully.");
    }

    // REMOVE

    private static void removeStudent(Scanner sc) {

        System.out.print("Enter ID to remove: ");
        int id = sc.nextInt();

        Iterator<Student> itr = students.iterator();
        boolean found = false;

        while (itr.hasNext()) {
            if (itr.next().getId() == id) {
                itr.remove();
                found = true;
                break;
            }
        }

        if (found) {
            writeStudentData();
            System.out.println("Student removed successfully.");
        } else {
            System.out.println("Student not found.");
        }
    }

    // UPDATE 

    private static void updateStudent(Scanner sc) {

        System.out.print("Enter ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Student s : students) {

            if (s.getId() == id) {

                System.out.print("Enter new Name (press Enter to skip): ");
                String name = sc.nextLine();
                if (!name.trim().isEmpty()) {
                    s.setName(name);
                }

                System.out.print("Enter new GPA (press Enter to skip): ");
                String gpaInput = sc.nextLine();
                if (!gpaInput.trim().isEmpty()) {
                    s.setGpa(Double.parseDouble(gpaInput));
                }

                System.out.print("Enter new City (press Enter to skip): ");
                String city = sc.nextLine();
                if (!city.trim().isEmpty()) {
                    s.setCity(city);
                }

                writeStudentData();
                System.out.println("Student updated successfully.");
                return;
            }
        }

        System.out.println("Student not found.");
    }

    // DISPLAY 

    private static void displayStudentsByName() {
        List<Student> sorted = new ArrayList<>(students);
        sorted.sort(Comparator.comparing(Student::getName));
        displayStudents(sorted);
    }

    private static void displayStudentsByGPA() {
        List<Student> sorted = new ArrayList<>(students);
        sorted.sort(Comparator.comparingDouble(Student::getGpa).reversed());
        displayStudents(sorted);
    }

    private static void displayStudents(List<Student> list) {

        if (list.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        System.out.printf("%-5s %-20s %-6s %-15s %-10s%n",
                "ID", "Name", "GPA", "City", "University");
        System.out.println("--------------------------------------------------------------");

        for (Student s : list) {
            System.out.printf("%-5d %-20s %-6.2f %-15s %-10s%n",
                    s.getId(),
                    s.getName(),
                    s.getGpa(),
                    s.getCity(),
                    s.getUniversity());
        }
    }
}

