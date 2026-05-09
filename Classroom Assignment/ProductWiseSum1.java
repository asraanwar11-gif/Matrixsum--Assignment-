import java.io.File;
import java.util.Scanner;
public class ProductWiseSum1
{
    public static void main(String[] args)
    {
        try {
            File f1 = new File("SalesEVESession.txt");
            Scanner sc = new Scanner(f1);

            sc.nextLine();
            int totalA = 0;
            int totalB = 0;
            int totalC = 0;
            int totalD = 0;

            while(sc.hasNextLine())
            {
                String line = sc.nextLine();
                String[] columns = line.split("\\s+");

                int price = Integer.parseInt(columns[3]);
                int qty = Integer.parseInt(columns[4]);

                int sales = price * qty;
                String product = columns[0];

                if(product.equalsIgnoreCase("A"))
                {
                    totalA += sales; 
                }
                else if(product.equalsIgnoreCase("B"))
                {
                    totalB +=sales;
                }
                else if(product.equalsIgnoreCase("C"))
                {
                    totalC += sales;
                }
                else if(product.equalsIgnoreCase("D"))
                {
                    totalD += sales;
                }
            }
            System.out.println("Product A = " + totalA);
            System.out.println("Product B = " + totalB);
            System.out.println("Product C = " + totalC);
            System.out.println("Product D = " + totalD);   

            sc.close();

        } 

        catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}