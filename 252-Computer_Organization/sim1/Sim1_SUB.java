/* Simulates a physical device that performs (signed) subtraction on
 * a 32-bit input.
 *
 * Author: Arsha Wissinger
 */

public class Sim1_SUB {
	public void execute() {
		Sim1_2sComplement twos = new Sim1_2sComplement();
		twos.in = b;
		twos.execute();
		b = twos.out;

		Sim1_ADD add = new Sim1_ADD();
		add.a = a;
		add.b = b;
		add.execute();
		sum = add.sum;
		carryOut = add.carryOut;
	}

	// --------------------
	// Don't change the following standard variables...
	// --------------------

	// inputs
	public RussWire[] a, b;

	// output
	public RussWire[] sum;

	public RussWire carryOut;

	public Sim1_SUB() {
		a = new RussWire[32];
		b = new RussWire[32];
		sum = new RussWire[32];
		for (int i = 0; i < 32; i++) {
			a[i] = new RussWire();
			b[i] = new RussWire();
			sum[i] = new RussWire();
		}
		carryOut = new RussWire();
		carryOut.set(false);
	}
}
