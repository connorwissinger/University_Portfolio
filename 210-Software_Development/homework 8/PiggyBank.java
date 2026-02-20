
// Arsha Wissinger
// This class models a real world PiggyBank to which pennies, nickels, dimes and quarters can be added.

public class PiggyBank {

	private int pennies;
	private int nickels;
	private int dimes;
	private int quarters;

	public PiggyBank(int pennies, int nickels, int dimes, int quarters) {
		this.pennies = pennies;
		this.nickels = nickels;
		this.dimes = dimes;
		this.quarters = quarters;
	}

	public double getTotal() {
		return (.01 * pennies) + (.05 * nickels) + (.10 * dimes) + (.25 * quarters);
	}

	public void addPennies(int i) {
		for (int j = 0; j < i; j++) {
			this.pennies++;
		}

	}

	public void addNickels(int i) {
		for (int j = 0; j < i; j++) {
			this.nickels++;
		}
	}

	public void addDimes(int i) {
		for (int j = 0; j < i; j++) {
			this.dimes++;
		}
	}

	public void addQuarters(int i) {
		for (int j = 0; j < i; j++) {
			this.quarters++;
		}
	}
}
