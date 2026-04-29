/* Richard Rosenthal
50402854
import Scanner
 */
import java.util.Scanner;

// Create class, main method, and Scanner

public class InternetDataPlanChecker{
    public static void main (String[] args){
        Scanner myScanner = new Scanner(System.in);

        System.out.print("Enter monthly data limit (GB) : ");
        double dataLimit = myScanner.nextDouble();

        System.out.print("Enter data used this month (GB) : ");
        double dataUsed = myScanner.nextDouble();
        System.out.println();

        if (dataUsed > dataLimit){
            System.out.println("Data limit exceeded");
        } else {
            System.out.println("Data usage is within the limit");
        }
        myScanner.close();

    } //end main
}//end class