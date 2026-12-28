package Oops;

/**
 * Demo for the OOP version. This class only creates objects and prints
 * results — all storage and calculations live in Student/StudentManager.
 *
 * Run this class (not BasicFunctions.Main) to see the OOP version.
 */
public class Main {

    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        loadSampleStudents(manager);

        System.out.println("==================================");
        System.out.println("     STUDENT MANAGEMENT SYSTEM");
        System.out.println("          (OOP VERSION)");
        System.out.println("==================================");

        displayStudents(manager);

        System.out.println("\n----- SEARCH EXAMPLE -----");
        displaySearchResult(manager, 113);
        displaySearchResult(manager, 999);

        System.out.println("\n----- CLASS STATISTICS -----");
        displayStatistics(manager);

        // The examples that were commented out in BasicFunctions.Main,
        // now actually running against the OOP version:
        System.out.println("\n----- ADD / REMOVE EXAMPLES -----");
        Student neha = new Student(115, "Neha", new int[]{80, 85, 90, 75, 88});
        System.out.println("Added Neha (115): " + manager.addStudent(neha));
        System.out.println("Added Neha again (115): " + manager.addStudent(neha)
                + "  <- duplicate ID rejected");
        System.out.println("Removed Rahul (112): " + manager.removeStudent(112));
        System.out.println("Removed Rahul again (112): " + manager.removeStudent(112)
                + "  <- not found, nothing removed");

        displayStudents(manager);
    }

    private static void loadSampleStudents(StudentManager manager) {
        // Same sample data as BasicFunctions.loadSampleStudents().
        manager.addStudent(new Student(111, "Yogesh", new int[]{85, 90, 78, 92, 88}));
        manager.addStudent(new Student(112, "Rahul", new int[]{70, 80, 75, 85, 90}));
        manager.addStudent(new Student(113, "Amit", new int[]{95, 92, 98, 90, 96}));
        manager.addStudent(new Student(114, "Priya", new int[]{88, 85, 90, 87, 91}));
    }

    private static void displayStudents(StudentManager manager) {
        System.out.println("\n----- STUDENT RECORDS -----");
        if (manager.getStudentCount() == 0) {
            System.out.println("There are no student records.");
            return;
        }
        for (Student student : manager.getStudents()) {
            System.out.println(student); // uses Student.toString()
        }
    }

    private static void displaySearchResult(StudentManager manager, int studentId) {
        Student student = manager.findStudent(studentId);
        if (student == null) {
            System.out.println("Student ID " + studentId + " was not found.");
        } else {
            System.out.println("Student found:");
            System.out.println(student);
        }
    }

    private static void displayStatistics(StudentManager manager) {
        if (manager.getStudentCount() == 0) {
            System.out.println("No records available for statistics.");
            return;
        }

        System.out.printf("Number of students: %d%n", manager.getStudentCount());
        System.out.printf("Class average: %.2f%%%n", manager.getClassAverage());
        System.out.printf("Pass percentage: %.2f%%%n", manager.getPassPercentage());

        System.out.println("\nHighest-scoring student:");
        System.out.println(manager.getHighestScorer());
        System.out.println("\nLowest-scoring student:");
        System.out.println(manager.getLowestScorer());
    }
}
