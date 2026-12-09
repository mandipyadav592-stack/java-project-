package mandip;

import java.util.Scanner;

class StudentGrade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int total = 0;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter marks of subject " + i + ": ");
            int marks = sc.nextInt();

            total = total + marks;
        }

        double percentage = total / 5.0;

        System.out.println("Total Marks = " + total);
        System.out.println("Percentage = " + percentage);

        switch ((int) percentage / 10) {
            case 10:
            case 9:
                System.out.println("Grade = A+");
                break;

            case 8:
                System.out.println("Grade = A");
                break;

            case 7:
                System.out.println("Grade = B");
                break;

            case 6:
                System.out.println("Grade = C");
                break;

            case 5:
                System.out.println("Grade = D");
                break;

            default:
                System.out.println("Grade = Fail");
        }

        sc.close();
    }
}