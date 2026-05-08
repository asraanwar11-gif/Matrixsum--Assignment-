import java .util.Scanner;
public class PartC
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number");
        int num = sc.nextInt();
        String result = converInTobinary(num);
        System.out.println("binary:" + result);
    }
    public static String converInTobinary(int number)
    {
        String binary = "";
        for(int num = number; num > 0; num = num / 2)
        {
            binary = (num %2) + binary;
        }
        return binary;
    }
}