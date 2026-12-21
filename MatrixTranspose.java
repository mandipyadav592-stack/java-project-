package learning;


import java.util.Scanner;

public class MatrixTranspose {

    // Method to accept matrix
    static void acceptMatrix(int matrix[][], Scanner sc) {

        System.out.println("Enter 9 elements:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                System.out.print("Enter element [" + i + "][" + j + "]: ");
                matrix[i][j] = sc.nextInt();
            }
        }
    }

    // Method to find transpose
    static int[][] transpose(int matrix[][]) {

        int trans[][] = new int[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                trans[i][j] = matrix[j][i];
            }
        }

        return trans;
    }

    // Method to display matrix
    static void displayMatrix(int matrix[][]) {

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                System.out.print(matrix[i][j] + "\t");
            }

            System.out.println();
        }
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int matrix[][] = new int[3][3];

        acceptMatrix(matrix, sc);

        System.out.println("\nOriginal Matrix:");
        displayMatrix(matrix);

        int trans[][] = transpose(matrix);

        System.out.println("\nTranspose Matrix:");
        displayMatrix(trans);

        sc.close();
    }
}
