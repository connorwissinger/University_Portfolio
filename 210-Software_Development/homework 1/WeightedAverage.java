
// Arsha Wissinger
// This program is used to calculate the weighted average of a grade.
import java.util.Scanner;

public class WeightedAverage {
	public static void main(String[] args) {
		System.out.println("This program computes a final course grade.");
		System.out.println();
		Scanner keyboard = new Scanner(System.in);
		System.out.print("Assignments: ");
		double assignments = keyboard.nextDouble();
		System.out.print(" Attendance: ");
		double attendance = keyboard.nextDouble();
		System.out.print("     Test 1: ");
		double test1 = keyboard.nextDouble();
		System.out.print("     Test 2: ");
		double test2 = keyboard.nextDouble();
		System.out.print("      Final: ");
		double final_exam = keyboard.nextDouble();
		double courseGrade = (.35 * assignments) + (.15 * test1) + (.15 * test2) + (.2 * final_exam)
				+ (.15 * attendance);
		System.out.println();
		System.out.print("Final Grade Percentage: " + Math.round(courseGrade * 10) / 10.0);
		keyboard.close();
	}
}
