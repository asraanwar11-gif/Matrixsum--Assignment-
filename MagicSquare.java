import java.util.Scanner;
public class MagicSquare
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the size of the matrix:");
        int n = input.nextInt();
        int[][] matrix = new int[n][n];
        System.out.println("Enter the elements of the matrix:");
        for(int r = 0; r < n; r++)
        {
            for(int c = 0; c < n; c++) 
            {
                matrix[r][c]= input.nextInt();
            }
        }
        System.out.println("The matrix is:");
        for(int r = 0; r < n;r++)
        {
            for(int c = 0; c < n; c++)
            {
                System.out.print(matrix[r][c] + " ");
            }
            System.out.println();
        }
        int magicConstant = n*(n * n + 1)/2;
        boolean isMagic = true;
        for(int r = 0; r < n; r++)
        {
            int rowSum=0;
            for(int c = 0; c < n; c++)
            {
                rowSum = rowSum + matrix[r][c];
            }
            if(rowSum != magicConstant)
            {
                System.out.println("Not a Magic Square!");
                isMagic = false;
            }
        }
        for(int c = 0; c < n; c++)
        {
            int colSum=0;
            for(int r =0; r < n; r++)
            {
                colSum = colSum + matrix[r][c];
            }
            if(colSum != magicConstant)
            {
                System.out.println("Not a Magic Square!");
                isMagic = false;
            }
        }
        int diagSum = 0;
        for(int i = 0; i < n; i++)
        {
            diagSum = diagSum + matrix[i][i];
        }
        if(diagSum != magicConstant)
        {
            System.out.println("Not a Magic Square!");
            isMagic = false;
        }
        int diagSum2 = 0;
        for(int i = 0; i < n; i++)
        {
            diagSum2 = diagSum2 + matrix[i][n-1-i];
        }
        if(diagSum2 != magicConstant)
        {
            System.out.println("Not a Magic Square!");
            isMagic = false;
        }
        if(isMagic == true)
        {
        System.out.println("It is a Magic Square!");
        }
    }
    
        
    
    
}