//Richard Rosenthal
//50402854

// import Scanner 
import java.util.Scanner;


//Create public class and main method
public class SmartHomeMonitor {
	public static void main(String[] args){
	Scanner myScanner = new Scanner(System.in);

	System.out.print("Enter the indoor tempature: ");
	double indoorTemp = myScanner.nextDouble();

	System.out.print("Enter the humidity percentage: ");
	double humidityPer = myScanner.nextDouble();

	System.out.print("Is the security system armed? (1 = yes, 0 = no):");
	int securitySystem = myScanner.nextInt();

	System.out.print("Enter number of open doors: ");
	int openDoorsNumber = myScanner.nextInt();
	System.out.println();

	System.out.println("============================="); //29
	System.out.println();

	boolean alertTriggered = false;

	if (indoorTemp > 78.0){
	alertTriggered = true;
	System.out.println("Temperature Alert: Too Warm");
	}
	System.out.println();

	if (humidityPer < 30.0){
	alertTriggered = true;
	System.out.println("Humidity Alert: Air Too Dry");
	}
	System.out.println();

	if (securitySystem == 1){
	alertTriggered = true;
	System.out.println("Security System is Armed");
	}
	System.out.println();

	if (openDoorsNumber > 0){
	alertTriggered = true;
	System.out.println("Warning: There are open doors");
	}
	System.out.println();

	if (alertTriggered == false){
	System.out.println("All systems normal");
	}

	System.out.println();
	System.out.println("=============================");

			myScanner.close();
	

	} // end main

} // end class 