// Arsha Wissinger
// This class is used to represent a course object holding information
// such as the course number, the assignments, the semester, the year, creidt hours,
// if the class has been completed, the letter grade, and lastly the percentage.

import java.util.ArrayList;

public class Course implements Comparable<Course> {
	private static int compareMethod;
	private String courseNum;
	private ArrayList<Assignment> assignments = new ArrayList<Assignment>();
	private String sem;
	private String year;
	private int creditHours;
	private boolean isCompleted = false;
	private double percentage = 0.0;
	private char letterGrade;

	// constructor
	public Course(String courseNum, String sem, String year, int credits) {
		this.courseNum = courseNum;
		this.sem = sem;
		this.year = year;
		this.creditHours = credits;
	}

	// getters and setters
	// @return the course credit hours
	public int getCreditHours() {
		return this.creditHours;
	}

	// @return the course completion standing
	public boolean getIsCompleted() {
		return this.isCompleted;
	}

	public void setIsCompleted() {
		this.isCompleted = true;
	}

	// @return the course grade percentage
	public double getPercentage() {
		return this.percentage;
	}

	// @return the course letter grade
	public char getLetterGrade() {
		return this.letterGrade;
	}


	// other methods
	// calculates the grade in the class based on assignment percentages
	public void calculatePercentage() {
		double pointsPossible = 0.0;
		double pointsEarned = 0.0;
		for (Assignment assignment : assignments) {
			if (assignment.getHasBeenGraded()) {
				pointsPossible += assignment.getPointsPossible();
				pointsEarned += assignment.getPointsEarned();
			}
		}
		this.percentage = pointsEarned / pointsPossible * 100.0;
	}

	// calculates the class letter grade in respect to class percentage
	public void calculateLetterGrade() {
		this.calculatePercentage();
		if (percentage <= 60.0)
			this.letterGrade = 'E';
		else if (percentage <= 70.0)
			this.letterGrade = 'D';
		else if (percentage <= 80.0)
			this.letterGrade = 'C';
		else if (percentage <= 90.0)
			this.letterGrade = 'B';
		else
			this.letterGrade = 'A';
	}

	// changes whether we are comparing by course number or by date.
	// @param - the integer value 1 or 2 representing comparing type
	public static void setCompareMethod(int compMethod) throws NotAValidCompareOptionException {
		if (compMethod != 0 && compMethod != 1) {
			throw new NotAValidCompareOptionException();
		}
		Course.compareMethod = compMethod;
	}

	// @return 1 -1 or 0 depending on the comparison between the two
	// @param - the other course that you are comparing to
	public int compareTo(Course other) {
		if (compareMethod == 0) {
			return this.courseNum.compareTo(other.courseNum);
		} else if (compareMethod == 1) {
			if (this.year.compareTo(other.year) == 0) {
				if (this.sem == "Fall") {
					if (other.sem == "Fall") {
						return 0;
					} else if (other.sem == "Summer" || other.sem == "Spring") {
						return 1;
					}
				} else if (this.sem == "Summer") {
					if (other.sem == "Fall") {
						return -1;
					} else if (other.sem == "Summer") {
						return 0;
					} else if (other.sem == "Spring") {
						return 1;
					}
				} else if (this.sem == "Spring") {
					if (other.sem == "Fall" || other.sem == "Summer") {
						return -1;
					} else if (other.sem == "Spring") {
						return 0;
					}
				}
			} else {
				if (Integer.parseInt(this.year) > Integer.parseInt(other.year)) {
					return 1;
				} else if (Integer.parseInt(this.year) == Integer.parseInt(other.year)) {
					return 0;
				} else {
					return -1;
				}
			}
		}
		return 0;
	}
	
	// @param - the assignment that you are adding to the course
	public void addAssignment(Assignment a) {
		if (a!=null) {
			this.assignments.add(a);
		}
	}
}
