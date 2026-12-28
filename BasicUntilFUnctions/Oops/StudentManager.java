package Oops;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Stores students and provides operations on them.
 *
 * This class replaces the static arrays and static helper methods in
 * BasicFunctions.Main. Notice that its methods return values (a Student,
 * a boolean, a double) instead of printing — deciding what to print is
 * the job of Main. That separation is what makes this class reusable
 * and testable later.
 */
public class StudentManager {

    // An ArrayList grows as needed: no fixed capacity of 100, and no
    // manual shifting of records when one is removed.
    private final List<Student> students = new ArrayList<>();

    public int getStudentCount() {
        return students.size();
    }

    // A read-only copy: callers can look at the students but cannot
    // add/remove them behind this manager's back.
    public List<Student> getStudents() {
        return Collections.unmodifiableList(new ArrayList<>(students));
    }

    /** Adds the student unless a student with the same ID already exists. */
    public boolean addStudent(Student student) {
        if (student == null || findStudent(student.getId()) != null) {
            return false;
        }
        students.add(student);
        return true;
    }

    /** Removes the student with this ID. Returns false if there is none. */
    public boolean removeStudent(int studentId) {
        Student student = findStudent(studentId);
        if (student == null) {
            return false;
        }
        students.remove(student);
        return true;
    }

    /** Returns the student with this ID, or null if there is none. */
    public Student findStudent(int studentId) {
        for (Student student : students) {
            if (student.getId() == studentId) {
                return student;
            }
        }
        return null;
    }

    /** The student with the highest percentage, or null if the list is empty. */
    public Student getHighestScorer() {
        Student highest = null;
        for (Student student : students) {
            if (highest == null
                    || student.getPercentage() > highest.getPercentage()) {
                highest = student;
            }
        }
        return highest;
    }

    /** The student with the lowest percentage, or null if the list is empty. */
    public Student getLowestScorer() {
        Student lowest = null;
        for (Student student : students) {
            if (lowest == null
                    || student.getPercentage() < lowest.getPercentage()) {
                lowest = student;
            }
        }
        return lowest;
    }

    public double getClassAverage() {
        if (students.isEmpty()) {
            return 0;
        }
        double totalPercentages = 0;
        for (Student student : students) {
            totalPercentages += student.getPercentage();
        }
        return totalPercentages / students.size();
    }

    public int getPassedStudentCount() {
        int passed = 0;
        for (Student student : students) {
            // 40% is the passing threshold, same as in BasicFunctions.Main.
            if (student.getPercentage() >= 40) {
                passed++;
            }
        }
        return passed;
    }

    public double getPassPercentage() {
        if (students.isEmpty()) {
            return 0;
        }
        return (getPassedStudentCount() / (double) students.size()) * 100;
    }
}
