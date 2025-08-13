package studentRecordManagementSystem;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentManagement sm = new StudentManagement();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search by Roll Number");
            System.out.println("4. Search by Name");
            System.out.println("5. Update Student");
            System.out.println("6. Remove Student");
            System.out.println("7. Sort by Name");
            System.out.println("8. Sort by Marks (Descending)");
            System.out.println("9. Exit");
            System.out.print("Enter choice: \n");
            int choice = sc.nextInt();
            
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Roll Number: ");
                    int rollNo = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();
                    sm.addStudent(new Student(rollNo, name, age, marks));
                    break;

                case 2:
                    sm.displayStudents();
                    break;

                case 3:
                    System.out.print("Enter Roll Number: ");
                    int rNo = sc.nextInt();
                    Student s = sm.searchByRollNumber(rNo);
                    if (s != null) {
                        System.out.println("✅ Found: " + s);
                    } else {
                        System.out.println("❌ Student not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Name: ");
                    String searchName = sc.nextLine();
                    ArrayList<Student> list = sm.searchByName(searchName);
                    if (list.isEmpty()) {
                        System.out.println("❌ No student found with that name.");
                    } else {
                        for (Student student : list) {
                            System.out.println(student);
                        }
                    }
                    break;

                case 5:
                    System.out.print("Enter Roll Number to Update: ");
                    int updateRoll = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();
                    System.out.print("Enter New Age: ");
                    int newAge = sc.nextInt();
                    System.out.print("Enter New Marks: ");
                    double newMarks = sc.nextDouble();
                    if (sm.updateStudent(updateRoll, newName, newAge, newMarks)) {
                        System.out.println("✅ Student updated.");
                    } else {
                        System.out.println("❌ Student not found.");
                    }
                    break;

                case 6:
                    System.out.print("Enter Roll Number to Remove: ");
                    int removeRoll = sc.nextInt();
                    if (sm.removeStudent(removeRoll)) {
                        System.out.println("✅ Student removed.");
                    } else {
                        System.out.println("❌ Student not found.");
                    }
                    break;

                case 7:
                    sm.sortByName();
                    break;

                case 8:
                    sm.sortByMarksDescending();
                    break;

                case 9:
                    System.out.println("🚪 Exiting... Goodbye!");
                    sc.close();
                    return ;
                default:
                    System.out.println("❌ Invalid choice.");
            }
        
        }//while closed 
    
    }
    
}
