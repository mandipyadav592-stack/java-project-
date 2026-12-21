
package learning;

import java.util.Scanner;

public class result {

    // Function to calculate grade
    static String calculateGrade(double percentage) {

        if (percentage >= 90) {
            return "Grade A";
        }
        else if (percentage >= 80) {
            return "Grade B";
        }
        else if (percentage >= 70) {
            return "Grade C";
        }
        else if (percentage >= 60) {
            return "Grade D";
        }
        else if (percentage >= 40) {
            return "Grade E";
        }
        else {
            return "Fail";
        }
    }

    public static void main(String[] args) {

        double total = 0;
        double percentage;

        Scanner sc = new Scanner(System.in);

        double marks[] = new double[7];

        // Accept marks and calculate total
        for (int i = 0; i < 7; i++) {

            System.out.println("Enter marks of subject " + (i + 1));
            marks[i] = sc.nextDouble();

            total = total + marks[i];
        }

        // Calculate percentage
        percentage = (total / 700) * 100;

        System.out.println("Total marks: " + total);
        System.out.println("Percentage: " + percentage + "%");

        // Display grade using function
        String grade = calculateGrade(percentage);

        System.out.println("Grade: " + grade);

        sc.close();
    }
}
