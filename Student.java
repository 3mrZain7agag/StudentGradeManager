// ================================================================
// Student.java
// Chapter 6: OOP Concepts  -->  defines the Student class
// ================================================================

public class Student {

    // Chapter 2: Data Types  |  Chapter 6: Encapsulation (private fields)
    private String   name;
    private int      id;
    private double[] grades;      // Chapter 5: Array
    private int      numGrades;

    private static final int MAX_SUBJECTS = 10;  // constant

    // ── Chapter 6: Constructor ──────────────────────────────────────────────
    public Student(String name, int id) {
        this.name      = name;
        this.id        = id;
        this.grades    = new double[MAX_SUBJECTS];  // Chapter 5: create array
        this.numGrades = 0;
    }

    // ================================================================
    //  Chapter 4: Methods
    // ================================================================

    // Add a grade for one subject
    public boolean addGrade(double grade) {
        if (numGrades >= MAX_SUBJECTS) {
            System.out.println("  [!] Cannot add more than " + MAX_SUBJECTS + " subjects.");
            return false;
        }
        grades[numGrades] = grade;   // Chapter 5: store in array
        numGrades++;
        return true;
    }

    // Calculate the average of all grades
    public double getAverage() {
        if (numGrades == 0) return 0.0;

        double sum = 0;
        for (int i = 0; i < numGrades; i++) {   // Chapter 3: for loop
            sum += grades[i];                    // Chapter 2: += operator
        }
        return sum / numGrades;
    }

    // Convert numeric average to a letter grade
    public String getLetterGrade() {
        double avg = getAverage();

        // Chapter 3: if / else-if  (Decision Making)
        if      (avg >= 90) return "A";
        else if (avg >= 80) return "B";
        else if (avg >= 70) return "C";
        else if (avg >= 60) return "D";
        else                return "F";
    }

    // Return true if student is passing (avg >= 60)
    public boolean isPassing() {
        return getAverage() >= 60;
    }

    // Chapter 6: Getters (Encapsulation)
    public String getName()      { return name;      }
    public int    getId()        { return id;        }
    public int    getNumGrades() { return numGrades; }

    // Print a formatted report card for this student
    public void display() {
        System.out.println("  --------------------------------------------------");
        System.out.printf ("  Name    : %s  (ID: %d)%n", name, id);

        System.out.print  ("  Grades  : ");
        for (int i = 0; i < numGrades; i++) {      // Chapter 5: loop array
            System.out.printf("%.1f  ", grades[i]);
        }
        if (numGrades == 0) System.out.print("No grades yet");
        System.out.println();

        System.out.printf ("  Average : %.2f%n",   getAverage());
        System.out.printf ("  Grade   : %s%n",     getLetterGrade());
        System.out.printf ("  Status  : %s%n",     isPassing() ? "PASS" : "FAIL");
        System.out.println("  --------------------------------------------------");
    }
}
