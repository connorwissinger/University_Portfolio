
// Arsha Wissinger
// This program is used to calculate minimum amount of coins to make up the input amount of change.
import java.util.Scanner;

public class MinimumCoins {
	public static void main(String[] args) {
		System.out.println("This program computes the minimum number of coins to make change for 0..99 cents.");
		System.out.println();
		Scanner keyboard = new Scanner(System.in);
		System.out.print("Enter change [0..99]: ");
		int total = keyboard.nextInt();
		keyboard.close();
		System.out.println();
		int left_after_half = total % 50;
		int half_dollar = total / 50;
		int left_after_quarter = left_after_half % 25;
		int quarter = left_after_half / 25;
		int left_after_dime = left_after_quarter % 10;
		int dime = left_after_quarter / 10;
		int left_after_nickel = left_after_dime % 5;
		int nickel = left_after_dime / 5;
		int pennie = left_after_nickel;
		System.out.println(half_dollar + " Half(ves)");
		System.out.println(quarter + " Quarter(s)");
		System.out.println(dime + " Dimes(s)");
		System.out.println(nickel + " Nickel(s)");
		System.out.println(pennie + " Penny(ies)");
	}
}