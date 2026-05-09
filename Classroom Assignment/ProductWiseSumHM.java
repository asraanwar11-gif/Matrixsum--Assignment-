import java.io.File;
import java.util.HashMap;
import java.util.Scanner;
public class ProductWiseSumHM
{
    public static void main(String[] args)
    {
        HashMap<String,Integer> hm = new HashMap<>();
        try {
            File f1 = new File("SalesEVESession.txt");
            Scanner sc = new Scanner(f1);
            sc.nextLine();
            while(sc.hasNextLine())
            {
                String Line = sc.nextLine();
                String[] columns = Line.split("\\s+");

                String product = columns[0];
                int price = Integer.parseInt(columns[3]);
                int qty = Integer.parseInt(columns[4]);

                int sales = price * qty;

                if(hm.containsKey(product))
                {
                    hm.put(product, hm.get(product) + sales);
                }
                else
                {
                    hm.put(product,sales);
                }
            }

            for(String key : hm.keySet())
            {
                System.out.println(key + "=" + hm.get(key));
            }
        } 

        catch (Exception e) {
            System.out.println("Error:" + e.getMessage());
        }
    }
}