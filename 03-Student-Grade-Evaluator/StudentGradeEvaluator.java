import java.util.Scanner;
public class StudentGradeEvaluator {
    static boolean areMarksValid(double[] marks) {
        for (double mark : marks) {
            if (!(mark >= 0 && mark <= 100)) {
                return false;
            }
        }
        return true;
    }

    static double calculateTotal(double[] marks) {

        double total = 0;

        for (double mark : marks) {
            total += mark;
        }

        return total;
    }

    static double calculateAverage(double total, int numberOfSubjects) {
        return total / numberOfSubjects;
    }

    static char calculateGrade(double average) {

        if (average >= 90) {
            return 'A';
        } else if (average >= 80) {
            return 'B';
        } else if (average >= 70) {
            return 'C';
        } else if (average >= 50) {
            return 'D';
        } else {
            return 'F';
        }
    }

    static void displayResult(String name, double total,
                              double average, char grade) {

        System.out.println("\n----- Student Result -----");
        System.out.println("Student: " + name);
        System.out.println("Total: " + total);
        System.out.printf("Average: %.2f%n", average);
        System.out.println("Grade: " + grade);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        double[] marks = new double[5];

        System.out.println("Enter marks for 5 subjects:");

        for (int i = 0; i < marks.length; i++) {
            System.out.print("Subject " + (i + 1) + ": ");
            marks[i] = sc.nextDouble();
        }

        if (!areMarksValid(marks)) {

            System.out.println(
                "Invalid marks! Enter marks between 0 and 100."
            );

        } else {

            double total = calculateTotal(marks);

            double average = calculateAverage(total, marks.length);

            char grade = calculateGrade(average);

            displayResult(name, total, average, grade);
        }

        sc.close();
    }
}
