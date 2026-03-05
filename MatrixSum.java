import java.util.Scanner;

public class MatrixSum {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = input.nextInt();

        System.out.print("Enter number of columns: ");
        int columns = input.nextInt();

        int[][] matrix = new int[rows][columns];

        System.out.println("Enter matrix elements:");
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                System.out.print("Element [" + r + "][" + c + "] = ");
                matrix[r][c] = input.nextInt();
            }
        }

        System.out.println("\nMatrix you entered:");
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                System.out.print(matrix[r][c] + " ");
            }
            System.out.println();
        }

        System.out.println("\nSum of Rows:");
        for (int r = 0; r < rows; r++) {
            int sum = 0;
            for (int c = 0; c < columns; c++) {
                sum += matrix[r][c];
            }
            System.out.println("Row " + (r + 1) + " = " + sum);
        }

        System.out.println("\nSum of Columns:");
        for (int c = 0; c < columns; c++) {
            int sum = 0;
            for (int r = 0; r < rows; r++) {
                sum += matrix[r][c];
            }
            System.out.println("Column " + (c + 1) + " = " + sum);
        }

        int forwardDiagonal = 0;
        int reverseDiagonal = 0;
        for (int f = 0; f < rows; f++) {
            forwardDiagonal += matrix[f][f];
            reverseDiagonal += matrix[f][columns - f - 1];
        }

        System.out.println("\nForward Diagonal Sum = " + forwardDiagonal);
        System.out.println("Reverse Diagonal Sum = " + reverseDiagonal);

        input.close();
    }
}
