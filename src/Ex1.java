import java.util.Scanner;
import java.util.Arrays;

public class Ex1 {
    private final Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        Ex1 ex1 = new Ex1();

        float[] studentGrades = ex1.getGrades();

        ex1.displaySortedGrades(studentGrades);
        ex1.displayAverageGrade(studentGrades);
        ex1.displayMaxMinGrade(studentGrades);
        ex1.countGrade(studentGrades);
    }

    public float[] getGrades() {
        System.out.print("How many students are there? ");
        int count = input.nextInt();

        if (count <= 0) return new float[0];

        float[] grades = new float[count];
        for (int i = 0; i < count; i++) {
            System.out.print("Enter grade for student " + (i + 1) + ": ");
            grades[i] = input.nextFloat();
        }
        return grades;
    }

    public void displaySortedGrades(float[] grades) {
        if (grades.length == 0) return;

        float[] sorted = grades.clone();
        Arrays.sort(sorted);

        System.out.print("\nSorted Grades: ");
        for (float grade : sorted) {
            System.out.print(grade + " ");
        }
        System.out.println();
    }

    public void displayAverageGrade(float[] grades) {
        if (grades.length == 0) return;

        float total = 0;
        for (float grade : grades) {
            total += grade;
        }
        System.out.printf("Average grade is: %.2f%n", total / grades.length);
    }

    public void displayMaxMinGrade(float[] grades) {
        if (grades.length == 0) return;

        float max = grades[0];
        float min = grades[0];

        for (float grade : grades) {
            if (grade > max) max = grade;
            if (grade < min) min = grade;
        }
        System.out.printf("Highest: %.2f | Lowest: %.2f%n", max, min);
    }

    public void countGrade(float[] grades) {
        if (grades.length == 0) return;

        System.out.print("Enter a grade to count: ");
        float targetGrade = input.nextFloat();

        int count = 0;
        for (float grade : grades) {
            if (grade == targetGrade) {
                count++;
            }
        }
        System.out.printf("The number of students with grade %.2f is: %d%n", targetGrade, count);
    }
}
