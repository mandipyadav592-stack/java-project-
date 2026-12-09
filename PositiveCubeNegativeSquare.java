package mandip;

import java.util.Scanner;

class PositiveCubeNegativeSquare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num > 0) {
            int cube = num * num * num;
            System.out.println("Number is Positive");
            System.out.println("Cube = " + cube);
        } else if (num < 0) {
            int square = num * num;
            System.out.println("Number is Negative");
            System.out.println("Square = " + square);
        } else {
            System.out.println("Number is Zero");
        }

        sc.close();
    }
}