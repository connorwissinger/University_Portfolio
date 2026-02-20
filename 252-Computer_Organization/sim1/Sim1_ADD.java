/* Simulates a physical device that performs (signed) addition on
 * a 32-bit input.
 *
 * Author: Arsha Wissinger
 */

public class Sim1_ADD {
	public void execute() {
		for (int i = 0; i < 32; i++) {
			if (i == 31) {
				if (a[i].get() == false && b[i].get() == false) {
					if (over == false) {
						sum[i].set(false);
						overflow.set(false);
						carryOut.set(false);
					} else {
						sum[i].set(true);
						overflow.set(true);
						carryOut.set(false);
					}
				} else if (a[i].get() == true && b[i].get() == true) {
					if (over == false) {
						sum[i].set(false);
						carryOut.set(true);
						overflow.set(true);
					} else {
						sum[i].set(true);
						carryOut.set(true);
						overflow.set(false);
					}
				} else if (a[i].get() == true || b[i].get() == true) {
					if (over == false) {
						sum[i].set(true);
						carryOut.set(true);
						overflow.set(true);
					} else {
						sum[i].set(false);
						carryOut.set(true);
						overflow.set(false);
					}
				}
			} else {
				if (a[i].get() == false && b[i].get() == false) {
					if (over == false) {
						sum[i].set(false);
					} else {
						sum[i].set(true);
						over = false;
					}
				} else if (a[i].get() == true && b[i].get() == true) {
					if (over == false) {
						sum[i].set(false);
						over = true;
					} else {
						sum[i].set(true);
						over = true;
					}
				} else if (a[i].get() == true || b[i].get() == true) {
					if (over == false) {
						sum[i].set(true);
					} else {
						sum[i].set(false);
					}
				}
			}
		}
	}

	// ------
	// It should not be necessary to change anything below this line,
	// although I'm not making a formal requirement that you cannot.
	// ------

	// inputs
	public RussWire[] a, b;

	// outputs
	public RussWire[] sum;
	public RussWire carryOut, overflow;
	public boolean over = false;

	public Sim1_ADD() {
		/*
		 * Instructor's Note:
		 *
		 * In Java, to allocate an array of objects, you need two steps: you first
		 * allocate the array (which is full of null references), and then a loop which
		 * allocates a whole bunch of individual objects (one at a time), and stores
		 * those objects into the slots of the array.
		 */

		a = new RussWire[32];
		b = new RussWire[32];
		sum = new RussWire[32];

		for (int i = 0; i < 32; i++) {
			a[i] = new RussWire();
			b[i] = new RussWire();
			sum[i] = new RussWire();
		}

		carryOut = new RussWire();
		overflow = new RussWire();
	}
}
