import java.util.Scanner;
public class PartB
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number");
        int num = sc.nextInt();
        int[] binary = convertInTobinary(num);
        for(int i = 0; i < binary.length; i++)
        {
            System.out.print(binary[i]);
        }
    }
    public static int[] convertInTobinary(int number)
    {
        int size = 0;
        int temp = number;
        while(temp > 0)
        {
            size++;
            temp = temp / 2;
        }
        int[] binary = new int[size];
        for(int i = size - 1; i >= 0; i--)
        {
            binary[i] = number % 2;
            number = number / 2;
        }
        return binary;
    }
}