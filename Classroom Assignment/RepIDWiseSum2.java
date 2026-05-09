import java.io.File;
import java.util.Scanner;
public class RepIDWiseSum2
{
    public static void main(String[] args)
    {
         try {
            File f1 = new File("SalesEVESession.txt");
            Scanner sc = new Scanner(f1);

            sc.nextLine();
            int totalE011 = 0;
            int totalE012 = 0;
            int totalE013 = 0;
            int totalE014 = 0;

            while(sc.hasNextLine())
            {
                String line = sc.nextLine();
                String[] columns = line.split("\\s+");

                int price = Integer.parseInt(columns[3]);
                int qty = Integer.parseInt(columns[4]);

                int sales = price * qty;
                String id = columns[6];

                if(id.equalsIgnoreCase("E011"))
                {
                    totalE011 += sales; 
                }
                else if(id.equalsIgnoreCase("E012"))
                {
                    totalE012 +=sales;
                }
                else if(id.equalsIgnoreCase("E013"))
                {
                    totalE013 += sales;
                }
                else if(id.equalsIgnoreCase("E014"))
                {
                    totalE014 += sales;
                }
            }
            System.out.println("E011 = " + totalE011);
            System.out.println("E012 = " + totalE012);
            System.out.println("E013 = " + totalE013);
            System.out.println("E014 = " + totalE014);   

            sc.close();

        } 

        catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    

         

    }
        
    
}