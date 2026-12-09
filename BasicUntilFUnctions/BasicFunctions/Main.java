package BasicFunctions;


public class Main {

    // Maximum number of student records the program can hold.
    // The arrays have room for 100 students, but studentCount tells
    // us how many positions currently contain actual student records.
    private static final int MAX_STUDENTS = 100;
    private static final int SUBJECT_COUNT = 5;
    private static final int MAX_MARKS_PER_SUBJECT = 100;

    // 1D array: each index stores one student's name.
    private static final String[] studentNames = new String[MAX_STUDENTS];

    // 1D array: the same index stores that student's unique ID.
    private static final int[] studentIds = new int[MAX_STUDENTS];

    // 2D array:
    // First index = student position (row).
    // Second index = subject position (column).
    private static final int[][] studentMarks =
            new int[MAX_STUDENTS][SUBJECT_COUNT];

    // Number of students currently stored in the arrays.
    // This is NOT the array capacity.
    private static int studentCount = 4;


    // ==================== MAIN METHOD ====================

    public static void main(String[] args) {

        loadSampleStudents();

        System.out.println("==================================");
        System.out.println("     STUDENT MANAGEMENT SYSTEM");
        System.out.println("==================================");

        displayStudents();

        System.out.println("\n----- SEARCH EXAMPLE -----");
        searchStudent(113);

        System.out.println("\n----- CLASS STATISTICS -----");
        displayStatistics();

        // Example of adding a student:
        // int[] newMarks = {80, 85, 90, 75, 88};
        // addStudent("Neha", 115, newMarks);

        // Example of removing a student:
        // removeStudent(112);
    }


    // ==================== SAMPLE DATA ====================

    public static void loadSampleStudents() {

        studentNames[0] = "Yogesh";
        studentIds[0] = 111;
        studentMarks[0] = new int[]{85, 90, 78, 92, 88};

        studentNames[1] = "Rahul";
        studentIds[1] = 112;
        studentMarks[1] = new int[]{70, 80, 75, 85, 90};

        studentNames[2] = "Amit";
        studentIds[2] = 113;
        studentMarks[2] = new int[]{95, 92, 98, 90, 96};

        studentNames[3] = "Priya";
        studentIds[3] = 114;
        studentMarks[3] = new int[]{88, 85, 90, 87, 91};
    }


    // ==================== ADD STUDENT ====================

    public static void addStudent(String name, int id, int[] marks) {

        if (studentCount >= MAX_STUDENTS) {
            System.out.println("Cannot add student: storage is full.");
            return;
        }

        if (findStudentIndex(id) != -1) {
            System.out.println("Cannot add student: this ID already exists.");
            return;
        }

        if (marks == null || marks.length != SUBJECT_COUNT) {
            System.out.println("Cannot add student: provide exactly five marks.");
            return;
        }

        for (int j = 0; j < SUBJECT_COUNT; j++) {
            if (marks[j] < 0 || marks[j] > MAX_MARKS_PER_SUBJECT) {
                System.out.println("Cannot add student: marks must be from 0 to 100.");
                return;
            }
        }

        // studentCount is the next free index.
        int newIndex = studentCount;

        studentNames[newIndex] = name;
        studentIds[newIndex] = id;

        // Copy all five subject marks.
        for (int j = 0; j < SUBJECT_COUNT; j++) {
            studentMarks[newIndex][j] = marks[j];
        }

        studentCount++;

        System.out.println("Student added successfully.");
    }


    // ==================== REMOVE STUDENT ====================

    public static void removeStudent(int studentId) {

        int index = findStudentIndex(studentId);

        if (index == -1) {
            System.out.println("Student not found. Nothing was removed.");
            return;
        }

        // Shift all records after the removed student to the left.
        // Names, IDs and marks must move together.
        for (int i = index; i < studentCount - 1; i++) {

            studentNames[i] = studentNames[i + 1];
            studentIds[i] = studentIds[i + 1];

            // Copy all five subject marks.
            for (int j = 0; j < SUBJECT_COUNT; j++) {
                studentMarks[i][j] = studentMarks[i + 1][j];
            }
        }

        // Decrease the number of active students.
        studentCount--;

        // Clear the previous last occupied position.
        studentNames[studentCount] = null;
        studentIds[studentCount] = 0;

        for (int j = 0; j < SUBJECT_COUNT; j++) {
            studentMarks[studentCount][j] = 0;
        }

        System.out.println("Student removed successfully.");
    }


    // ==================== SEARCH BY ID ====================

    public static int findStudentIndex(int studentId) {

        for (int i = 0; i < studentCount; i++) {

            if (studentIds[i] == studentId) {
                return i;
            }
        }

        // -1 means student was not found.
        return -1;
    }


    public static void searchStudent(int studentId) {

        int index = findStudentIndex(studentId);

        if (index == -1) {
            System.out.println("Student ID " + studentId + " was not found.");
            return;
        }

        System.out.println("Student found:");
        displayOneStudent(index);
    }


    // ==================== DISPLAY STUDENTS ====================

    public static void displayStudents() {

        System.out.println("\n----- STUDENT RECORDS -----");

        if (studentCount == 0) {
            System.out.println("There are no student records.");
            return;
        }

        for (int i = 0; i < studentCount; i++) {
            displayOneStudent(i);
        }
    }


    public static void displayOneStudent(int index) {

        System.out.println("\nStudent ID: " + studentIds[index]);
        System.out.println("Name: " + studentNames[index]);

        System.out.print("Marks: ");

        for (int j = 0; j < SUBJECT_COUNT; j++) {

            System.out.print(studentMarks[index][j]);

            if (j < SUBJECT_COUNT - 1) {
                System.out.print(", ");
            }
        }

        System.out.printf("%nPercentage: %.2f%%%n",
                calculatePercentage(index));
    }


    // ==================== CALCULATE PERCENTAGE ====================

    public static double calculatePercentage(int studentIndex) {

        int totalMarks = 0;

        for (int j = 0; j < SUBJECT_COUNT; j++) {
            totalMarks += studentMarks[studentIndex][j];
        }

        int maximumMarks = SUBJECT_COUNT * MAX_MARKS_PER_SUBJECT;

        // Convert to double to avoid integer division.
        return (totalMarks / (double) maximumMarks) * 100;
    }


    // ==================== HIGHEST SCORER ====================

    public static void findHighestScorer() {

        if (studentCount == 0) {
            System.out.println("No students available.");
            return;
        }

        double highestPercentage = calculatePercentage(0);
        int highestIndex = 0;

        for (int i = 1; i < studentCount; i++) {

            double currentPercentage = calculatePercentage(i);

            if (currentPercentage > highestPercentage) {

                highestPercentage = currentPercentage;
                highestIndex = i;
            }
        }

        System.out.println("Highest-scoring student:");
        displayOneStudent(highestIndex);
    }


    // ==================== LOWEST SCORER ====================

    public static void findLowestScorer() {

        if (studentCount == 0) {
            System.out.println("No students available.");
            return;
        }

        double lowestPercentage = calculatePercentage(0);
        int lowestIndex = 0;

        for (int i = 1; i < studentCount; i++) {

            double currentPercentage = calculatePercentage(i);

            if (currentPercentage < lowestPercentage) {

                lowestPercentage = currentPercentage;
                lowestIndex = i;
            }
        }

        System.out.println("Lowest-scoring student:");
        displayOneStudent(lowestIndex);
    }


    // ==================== CLASS STATISTICS ====================

    public static void displayStatistics() {

        if (studentCount == 0) {
            System.out.println("No records available for statistics.");
            return;
        }

        double totalPercentages = 0;
        int passedStudents = 0;

        for (int i = 0; i < studentCount; i++) {

            double percentage = calculatePercentage(i);

            totalPercentages += percentage;

            // 40% is the passing threshold.
            if (percentage >= 40) {
                passedStudents++;
            }
        }

        double classAverage = totalPercentages / studentCount;

        double passPercentage =
                (passedStudents / (double) studentCount) * 100;

        System.out.printf("Number of students: %d%n", studentCount);
        System.out.printf("Class average: %.2f%%%n", classAverage);
        System.out.printf("Pass percentage: %.2f%%%n", passPercentage);

        findHighestScorer();
        findLowestScorer();
    }
}

