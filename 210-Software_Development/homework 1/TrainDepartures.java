
// Arsha Wissinger
// This program is designed to take two train departure times and calculate the difference in hours and minutes.
import java.util.Scanner;

public class TrainDepartures {
	public static void main(String[] args) {
		System.out.println("This program computes the difference between two times on the same day");
		System.out.println();
		Scanner keyboard = new Scanner(System.in);
		System.out.print("Train A departs at: ");
		int train1 = keyboard.nextInt();
		System.out.print("Train B departs at: ");
		int train2 = keyboard.nextInt();
		keyboard.close();
		int train1_hours = train1 / 100;
		int train1_minutes = train1 % 100;
		int train2_hours = train2 / 100;
		int train2_minutes = train2 % 100;
		int min_mins = Math.min(train1_minutes, train2_minutes);
		if (train1 == train2) {
			System.out.println();
			System.out.println("Difference: 0 hours and 0 minutes");
		}
		if (train1 > train2) {
			int minute_difference = Math.abs(train1_minutes - train2_minutes);
			int hour_difference = train1_hours - train2_hours;
			if (hour_difference == 0) {
				System.out.println();
				System.out.println("Difference: 0 hours and " + minute_difference + " minutes");
			}
			if (hour_difference != 0) {
				if (min_mins == train2_minutes) {
					System.out.println();
					System.out
							.println("Difference: " + hour_difference + " hours and " + minute_difference + " minutes");
				}
				if (min_mins != train2_minutes) {
					int total_minutes = (hour_difference * 60) - minute_difference;
					int final_hours = total_minutes / 60;
					int final_minutes = total_minutes % 60;
					System.out.println();
					System.out.println("Difference: " + final_hours + " hours and " + final_minutes + " minutes");
				}
			}
		}
		if (train2 > train1) {
			int minute_difference = Math.abs(train2_minutes - train1_minutes);
			int hour_difference = train2_hours - train1_hours;
			if (hour_difference == 0) {
				System.out.println();
				System.out.println("Difference: 0 hours and " + minute_difference + " minutes");
			}
			if (hour_difference != 0) {
				if (min_mins == train1_minutes) {
					System.out.println();
					System.out
							.println("Difference: " + hour_difference + " hours and " + minute_difference + " minutes");
				}
				if (min_mins != train1_minutes) {
					int total_minutes = (hour_difference * 60) - minute_difference;
					int final_hours = total_minutes / 60;
					int final_minutes = total_minutes % 60;
					System.out.println();
					System.out.println("Difference: " + final_hours + " hours and " + final_minutes + " minutes");
				}
			}
		}
	}
}