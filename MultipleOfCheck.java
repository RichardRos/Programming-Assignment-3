//Richard Rosenthal 
//50402854

//import Scanner and Random class
import java.util.Scanner;
import java.util.Random;

//Create public class
public class MultipleOfCheck{
	public static void main(String[] args){
	Scanner myScanner = new Scanner(System.in);
	Random randomGen = new Random();

	int randomNumber = randomGen.nextInt(90) + 10;
	System.out.printf("Random number: %d\n", randomNumber);

	System.out.print("Enter a divisor: ");
	int divisor = myScanner.nextInt();

	boolean isMultiple = (randomNumber % divisor == 0);

	System.out.printf("Is %d a multiple of %d? %b\n", randomNumber, divisor, isMultiple);

		myScanner.close();
	}//end main
}//end class