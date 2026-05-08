import java.util.Scanner;
public class PartA
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number");
        int number = sc.nextInt();
        String binary = "";
        for(int num = number; num > 0; num = num / 2)
        {
            binary = (num %2) + binary;
        }
        System.out.println("binary:" + binary);
    }
}