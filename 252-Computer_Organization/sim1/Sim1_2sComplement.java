/* Simulates a physical device that performs 2's complement on a 32-bit input.
 *
 * Author: Arsha Wissinger
 */

public class Sim1_2sComplement {
	public void execute() {
		for (int i = 0; i < 32; i++) {
			if (in[i].get() == true) {
				out[i].set(false);
			} else {
				out[i].set(true);
			}
		}

		Sim1_ADD addOne = new Sim1_ADD();
		addOne.a = in;
		addOne.b = one;
		addOne.execute();
		out = addOne.sum;

	}

	// you shouldn't change these standard variables...
	public RussWire[] in;
	public RussWire[] out;

	public RussWire[] one;

	public Sim1_2sComplement() {
		in = new RussWire[32];
		out = new RussWire[32];
		one = new RussWire[32];

		for (int i = 0; i < 32; i++) {
			in[i] = new RussWire();
			out[i] = new RussWire();
			if (i == 0) {
				one[i].set(true);
			} else {
				one[i].set(false);
			}
		}
	}
}
