package mandip;

import java.util.Scanner;

class EvenSquare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num % 2 == 0) {
            int square = num * num;
            System.out.println("Number is Even");
            System.out.println("Square = " + square);
        } else {
            System.out.println("Number is Odd");
        }

        sc.close();
    }
}
