import java.util.Scanner;


public class Collatz {
	public static void main (String ... args) {
		System.out.println ("Collatz calculator running, enter a number: ");
		Scanner scanner = new Scanner(System.in);
	        long number = scanner.nextLong();
		if (number < 1) {
	            System.out.println("Please enter a positive whole number.");
        	    return;
	        }
        	System.out.println("You entered: " + number);
	
		System.out.print(number + " ");
		long stepCounter = 0;
		long highestNumberReached = number;
		while (number != 1) {
			if (number%2 == 0 ) {
				number = number / 2;
			}
			else {
				number = (number * 3) + 1;
			}
			System.out.print(number + " ");
			
			stepCounter++;
			highestNumberReached = Math.max(highestNumberReached, number);
		}
		System.out.println();
		System.out.println("That took " + stepCounter + " steps");
		System.out.println("Highest value reached was: " + highestNumberReached);
	}
}

