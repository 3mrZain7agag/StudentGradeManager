// ================================================================
// Main.java
// Chapter 1: Introduction  -->  entry point of the program
// ================================================================

import java.util.Scanner;   // for reading user input

public class Main {

    // Chapter 5: Array to hold all students
    static Student[] students = new Student[50];
    static int studentCount   = 0;

    static Scanner scanner = new Scanner(System.in);

    // ================================================================
    //  Chapter 4: Methods  (one method per feature)
    // ================================================================

    // ── MAIN METHOD ────────────────────────────────────────────────
    public static void main(String[] args) {

        System.out.println("============================================");
        System.out.println("       STUDENT GRADE MANAGER SYSTEM        ");
        System.out.println("============================================");

        // Chapter 3: while loop  (keeps menu running until user exits)
        boolean running = true;
        while (running) {
            showMenu();
            int choice = readInt("Enter your choice: ");

            // Chapter 3: switch statement  (Decision Making)
            switch (choice) {
                case 1: addStudent();        break;
                case 2: addGrade();          break;
                case 3: displayAll();        break;
                case 4: searchStudent();     break;
                case 5: removeStudent();     break;
                case 6: showTopStudent();    break;
                case 7: showStats();         break;
                case 0:
                    System.out.println("\nGoodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("[!] Invalid choice. Try again.");
            }
        }
    }

    // ── Print the main menu ────────────────────────────────────────
    static void showMenu() {
        System.out.println("\n============ MAIN MENU ============");
        System.out.println("  1. Add Student");
        System.out.println("  2. Add Grade to Student");
        System.out.println("  3. Display All Students");
        System.out.println("  4. Search Student");
        System.out.println("  5. Remove Student");
        System.out.println("  6. Show Top Student");
        System.out.println("  7. Show Class Statistics");
        System.out.println("  0. Exit");
        System.out.println("===================================");
    }

    // ── 1. Add a new student ───────────────────────────────────────
    static void addStudent() {
        if (studentCount >= 50) {
            System.out.println("[!] Student list is full (max 50).");
            return;
        }

        System.out.print("Enter student name : ");
        String name = scanner.nextLine();

        int id = readInt("Enter student ID   : ");

        // Check for duplicate ID  (Chapter 3: loop + if)
        for (int i = 0; i < studentCount; i++) {
            if (students[i].getId() == id) {
                System.out.println("[!] A student with ID " + id + " already exists.");
                return;
            }
        }

        // Chapter 6: create a new Student object
        students[studentCount] = new Student(name, id);
        studentCount++;
        System.out.println("[+] Student '" + name + "' added successfully.");
    }

    // ── 2. Add a grade to a student ────────────────────────────────
    static void addGrade() {
        int id    = readInt("Enter student ID : ");
        int index = findById(id);

        // Chapter 3: if / else
        if (index == -1) {
            System.out.println("[!] Student not found.");
            return;
        }

        double grade = readDouble("Enter grade (0-100): ");

        // Chapter 7: validate the grade value
        if (grade < 0 || grade > 100) {
            System.out.println("[!] Grade must be between 0 and 100.");
            return;
        }

        students[index].addGrade(grade);   // Chapter 6: call method on object
        System.out.println("[+] Grade added to " + students[index].getName());
    }

    // ── 3. Display all students ────────────────────────────────────
    static void displayAll() {
        if (studentCount == 0) {
            System.out.println("[!] No students registered yet.");
            return;
        }

        System.out.println("\n========== ALL STUDENTS ==========");
        for (int i = 0; i < studentCount; i++) {   // Chapter 3: for loop
            students[i].display();                  // Chapter 6: method call
        }
    }

    // ── 4. Search for a student by ID or name ─────────────────────
    static void searchStudent() {
        System.out.println("  Search by:  1) ID    2) Name");
        int choice = readInt("  Your choice: ");

        if (choice == 1) {
            int id    = readInt("Enter ID: ");
            int index = findById(id);
            if (index != -1) students[index].display();
            else System.out.println("[!] Student not found.");

        } else if (choice == 2) {
            System.out.print("Enter name (or part of it): ");
            String keyword = scanner.nextLine().toLowerCase();   // Chapter 2: String
            boolean found  = false;

            for (int i = 0; i < studentCount; i++) {
                if (students[i].getName().toLowerCase().contains(keyword)) {
                    students[i].display();
                    found = true;
                }
            }
            if (!found) System.out.println("[!] No matching students found.");

        } else {
            System.out.println("[!] Invalid option.");
        }
    }

    // ── 5. Remove a student ────────────────────────────────────────
    static void removeStudent() {
        int id    = readInt("Enter student ID to remove: ");
        int index = findById(id);

        if (index == -1) {
            System.out.println("[!] Student not found.");
            return;
        }

        String removedName = students[index].getName();

        // Shift the array left to fill the gap  (Chapter 5: array manipulation)
        for (int i = index; i < studentCount - 1; i++) {
            students[i] = students[i + 1];
        }
        students[studentCount - 1] = null;
        studentCount--;

        System.out.println("[-] Student '" + removedName + "' removed.");
    }

    // ── 6. Show the student with the highest average ───────────────
    static void showTopStudent() {
        if (studentCount == 0) {
            System.out.println("[!] No students registered yet.");
            return;
        }

        int topIndex = 0;
        for (int i = 1; i < studentCount; i++) {   // Chapter 3: for loop
            if (students[i].getAverage() > students[topIndex].getAverage()) {
                topIndex = i;
            }
        }

        System.out.println("\n*** TOP STUDENT ***");
        students[topIndex].display();
    }

    // ── 7. Show class statistics ───────────────────────────────────
    static void showStats() {
        if (studentCount == 0) {
            System.out.println("[!] No students registered yet.");
            return;
        }

        // Chapter 2: variables to accumulate values
        int    passing    = 0;
        int    failing    = 0;
        double totalAvg   = 0;

        for (int i = 0; i < studentCount; i++) {
            if (students[i].isPassing()) passing++;   // Chapter 3: if
            else                         failing++;
            totalAvg += students[i].getAverage();     // Chapter 2: += operator
        }

        System.out.println("\n========== CLASS STATISTICS ==========");
        System.out.println("  Total Students  : " + studentCount);
        System.out.println("  Passing         : " + passing);
        System.out.println("  Failing         : " + failing);
        System.out.printf ("  Class Average   : %.2f%n", totalAvg / studentCount);
        System.out.println("======================================");
    }

    // ================================================================
    //  Helper Methods  (Chapter 4: Methods  |  Chapter 7: Exception Handling)
    // ================================================================

    // Find a student's index in the array by their ID, return -1 if not found
    static int findById(int id) {
        for (int i = 0; i < studentCount; i++) {
            if (students[i].getId() == id) return i;
        }
        return -1;
    }

    // Safely read an integer from the user
    // Chapter 7: try-catch to handle bad input (e.g. user types letters)
    static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {   // Chapter 7: Exception Handling
                System.out.println("[!] Please enter a valid whole number.");
            }
        }
    }

    // Safely read a double from the user
    // Chapter 7: try-catch to handle bad input
    static double readDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = Double.parseDouble(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {   // Chapter 7: Exception Handling
                System.out.println("[!] Please enter a valid number.");
            }
        }
    }
}
