/* Richard Rosenthal
50402854
import Scanner
 */

import java.util.Scanner;

//Create public class, main method, and myScanner

public class ShippingCostCategory {
    public static void main(String[] args){
        Scanner myScanner = new Scanner(System.in);

        System.out.print("Enter the package weight (lbs) : ");
        double packageWeight = myScanner.nextDouble();

        if (packageWeight < 1.0){
            System.out.println("Shipping Category: Letter");
        }else if (packageWeight < 5.0){
            System.out.println("Shipping Category: Small Box");
        }else if (packageWeight < 20.0){
            System.out.println("Shipping Category: Medium Box");
        }else {
            System.out.println("Shipping Category: Oversize");
        }
    myScanner.close();
    }//end main
}//end class