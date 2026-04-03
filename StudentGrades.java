import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StudentGrades {
    public static void main(String[] args) {
        HashMap<String, Double> studentGrades = new HashMap<>();
        
        studentGrades.put("John", 3.0);
        studentGrades.put("AwesomeJohn", 3.4);
        studentGrades.put("EVILJohn", 0.3);
        studentGrades.put("NeutralJohn", 1.0);
        studentGrades.put("Jane", 3.1);
        studentGrades.put("Johnathan", 4.0);
        studentGrades.put("Doe", 2.0);
        studentGrades.put("Michael", 3.5); //Michael was fortunate enough to get adopted by the john family, they are so kind
        // i ran out of john names to add more but it works
        
        System.out.println("all students (John Family) and their GPAs:");
        for (Map.Entry<String, Double> entry : studentGrades.entrySet()) {  // i hate Type mismatch errors
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        
        findBestJohnGPA(studentGrades);
        
        double average = calculateAverageGPA(studentGrades);
        System.out.printf("\naverage GPA of all students: %.2f\n", average);
        
        countStudentsBelowAverage(studentGrades, average);
    }
    
    public static void findBestJohnGPA(HashMap<String, Double> grades) {
        if (grades.isEmpty()) {
            System.out.println("Johns are dead.");
            return;
        }
        
        // find the best john out there
        double maxGPA = Collections.max(grades.values());
        
        List<String> topStudents = new ArrayList<>();
        for (Map.Entry<String, Double> entry : grades.entrySet()) {
            if (entry.getValue() == maxGPA) {
                topStudents.add(entry.getKey());
            }
        }
        System.out.println("\nHighest GPA: " + maxGPA);
        if (topStudents.size() == 1) {
            System.out.println("Student with highest GPA: " + topStudents.get(0));
        } else {
            System.out.println("Students with highest GPA: " + String.join(", ", topStudents));
        }
    }
    public static double calculateAverageGPA(HashMap<String, Double> grades) {
        if (grades.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;

        for (double gpa : grades.values()) {
            sum += gpa;
        }
        return sum / grades.size();
    }
    
    public static void countStudentsBelowAverage(HashMap<String, Double> grades, double average) {
        int count = 0;

        List<String> belowAverageJohns = new ArrayList<>();
        
        for (Map.Entry<String, Double> entry : grades.entrySet()) {
            if (entry.getValue() < average) {
                count++;
                belowAverageJohns.add(entry.getKey());
            }
        }
        
        System.out.println("\nnumber of johns with GPA below average (" + String.format("%.2f", average) + "): " + count);
        
        if (count > 0) {
            System.out.println("students below average: " + String.join(", ", belowAverageJohns));
        }
    }
}