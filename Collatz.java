import java.util.Scanner;

public class Collatz {
	public static void main (String ... args) {
		System.out.println ("Collatz calculator running, enter a number: ");
		Scanner scanner = new Scanner(System.in);
	        int number = scanner.nextInt();
        	System.out.println("You entered: " + number);
	
		System.out.print(number + " ");
		int stepCounter = 0;
		int highestNumberReached = number;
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

