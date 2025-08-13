package studentRecordManagementSystem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class StudentManagement {

    ArrayList<Student> students = new ArrayList<>();

    // 1. Add Student
    public void addStudent(Student s) {
        students.add(s);
        System.out.println("✅ Student added successfully!");
    }

    // 2. Display Students
    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("❌ No students found.");
        } else {
            for (Student s : students) {
                System.out.println(s);
            }
        }
    }

    // 3. Search by Roll Number
    public Student searchByRollNumber(int rollNo) {
        for (Student s : students) {
            if (s.getRollNumber() == rollNo) {
                return s;
            }
        }
        return null;
    }

    // 4. Search by Name
    public ArrayList<Student> searchByName(String name) {
        ArrayList<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) {
                result.add(s);
            }
        }
        return result;
    }

    // 5. Update Student
    public boolean updateStudent(int rollNo, String newName, int newAge, double newMarks) {
        Student s = searchByRollNumber(rollNo);
        if (s != null) {
            s.setName(newName);
            s.setAge(newAge);
            s.setMarks(newMarks);
            return true;
        }
        return false;
    }

    // 6. Remove Student
    public boolean removeStudent(int rollNo) {
        Student s = searchByRollNumber(rollNo);
        if (s != null) {
            students.remove(s);
            return true;
        }
        return false;
    }

    // 7. Sort by Name
    public void sortByName() {
        Collections.sort(students, Comparator.comparing(Student::getName));
        System.out.println("📛 Students sorted by name.");
    }

    // 8. Sort by Marks Descending
    public void sortByMarksDescending() {
        Collections.sort(students, Comparator.comparing(Student::getMarks).reversed());
        System.out.println("📊 Students sorted by marks (high to low).");
    }
}
