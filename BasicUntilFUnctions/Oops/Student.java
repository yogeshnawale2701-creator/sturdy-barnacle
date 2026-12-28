package Oops;

import java.util.Arrays;

/**
 * One student: an ID, a name and marks for five subjects.
 *
 * This class replaces the three parallel arrays from BasicFunctions.Main
 * (studentNames / studentIds / studentMarks). All data that belongs to one
 * student now lives inside one object, so the records can never get out
 * of sync with each other.
 */
public class Student {

    public static final int SUBJECT_COUNT = 5;
    public static final int MAX_MARKS_PER_SUBJECT = 100;

    // Private fields: nobody outside this class can change them directly.
    // Access goes through the getters (and setName) below.
    private final int id; // final = set once in the constructor, never changed
    private String name;
    private final int[] marks;

    /**
     * Creates a student only if the data is valid.
     * Invalid data throws IllegalArgumentException, so a Student object
     * with a blank name or marks outside 0-100 can never exist.
     */
    public Student(int id, String name, int[] marks) {
        if (id <= 0) {
            throw new IllegalArgumentException("Student ID must be positive.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Student name must not be blank.");
        }
        if (marks == null || marks.length != SUBJECT_COUNT) {
            throw new IllegalArgumentException(
                    "Provide exactly " + SUBJECT_COUNT + " marks.");
        }
        for (int mark : marks) {
            if (mark < 0 || mark > MAX_MARKS_PER_SUBJECT) {
                throw new IllegalArgumentException(
                        "Marks must be from 0 to " + MAX_MARKS_PER_SUBJECT + ".");
            }
        }

        this.id = id;
        this.name = name.trim();
        // Copy the array instead of keeping the caller's reference:
        // if the caller later changes their array, this student is unaffected.
        this.marks = Arrays.copyOf(marks, marks.length);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Student name must not be blank.");
        }
        this.name = name.trim();
    }

    // Return a copy, not the real array, for the same reason as in the constructor.
    public int[] getMarks() {
        return Arrays.copyOf(marks, marks.length);
    }

    public int getTotalMarks() {
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        return total;
    }

    public double getPercentage() {
        int maximumMarks = SUBJECT_COUNT * MAX_MARKS_PER_SUBJECT;
        // Cast to double to avoid integer division.
        return (getTotalMarks() / (double) maximumMarks) * 100;
    }

    // Display format lives here (toString) instead of a displayOneStudent(index) method.
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nStudent ID: ").append(id);
        sb.append("\nName: ").append(name);
        sb.append("\nMarks: ");
        for (int i = 0; i < marks.length; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(marks[i]);
        }
        sb.append(String.format("%nPercentage: %.2f%%", getPercentage()));
        return sb.toString();
    }
}
