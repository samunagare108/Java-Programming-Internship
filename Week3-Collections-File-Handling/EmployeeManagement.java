
import java.util.*;
import java.io.*;

public class EmployeeManagement {

    static ArrayList<Employee> employees = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== EMPLOYEE MANAGEMENT =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Save Employees");
            System.out.println("4. Load Employees");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    try {
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Department: ");
                        String department = sc.nextLine();

                        System.out.print("Enter Salary: ");
                        double salary = sc.nextDouble();
                        sc.nextLine();

                        if (id <= 0 || salary < 0 ||
                            name.trim().isEmpty() ||
                            department.trim().isEmpty()) {
                            throw new IllegalArgumentException("Invalid employee details!");
                        }

                        employees.add(new Employee(id, name, department, salary));
                        System.out.println("Employee added successfully!");

                    } catch (InputMismatchException e) {
                        System.out.println("Please enter valid input!");
                        sc.nextLine();
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 2:
                    if (employees.isEmpty()) {
                        System.out.println("No employees found!");
                    } else {
                        for (Employee emp : employees) {
                            emp.displayEmployee();
                        }
                    }
                    break;

                case 3:
                    try {
                        FileWriter fw = new FileWriter("employees.txt");

                        for (Employee emp : employees) {
                            fw.write(emp.toFileString() + "\n");
                        }

                        fw.close();
                        System.out.println("Data saved successfully!");

                    } catch (IOException e) {
                        System.out.println("File error: " + e.getMessage());
                    }
                    break;

                case 4:
                    try {
                        employees.clear();

                        BufferedReader br = new BufferedReader(
                            new FileReader("employees.txt"));

                        String line;

                        while ((line = br.readLine()) != null) {
                            String[] data = line.split(",");

                            Employee emp = new Employee(
                                Integer.parseInt(data[0]),
                                data[1],
                                data[2],
                                Double.parseDouble(data[3])
                            );

                            employees.add(emp);
                        }

                        br.close();
                        System.out.println("Data loaded successfully!");

                    } catch (IOException | NumberFormatException | ArrayIndexOutOfBoundsException e) {
                        System.out.println("Unable to load file: " + e.getMessage());
                    }
                    break;

                case 5:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
