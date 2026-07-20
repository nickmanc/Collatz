import java.util.Scanner;

public class Collatz {
	public static void main (String ... args) {
		System.out.println ("Collatz calculator running, enter a number: ");
		Scanner scanner = new Scanner(System.in);
	        int number = scanner.nextInt();
        	System.out.println("You entered: " + number);
	}
}

