import java.util.Scanner;

public class madlibs {

	public static void main(String[] args) {
		madlibs();
	}

	public static void madlibs() {
		System.out.print("Welcome, we are going to play a game of madlibs! Your sentence is: ");
		System.out.println("The _____ dog was running quickly!");
		Scanner keyboard = new Scanner(System.in);
		System.out.print("Type an adjective: ");
		String adjective = keyboard.next();
		System.out.println("Your sentence is: The " + adjective + " dog was running quickly!");
	}

}
