// Arsha Wissinger
// This class is used to represent an Assignment object holding
// information such as the assignment name, the points possible, the points
// earned, the graded status of the assignment, and the grade percentage.

public class Assignment {
	private String name;
	private double pointsPossible;
	private double pointsEarned;
	private boolean graded;
	private double percentage;

	// constructor
	public Assignment(String name, double pointsPossible) {
		this.name = name;
		this.pointsPossible = pointsPossible;
		this.pointsEarned = 0.0;
		this.graded = false;
		this.percentage = 0.0;
	}

	// getters and setters
	// @return the assignment name
	public String getName() {
		return this.name;
	}

	// @return the points obtainable
	public double getPointsPossible() {
		return this.pointsPossible;
	}

	// @return the points earned
	public double getPointsEarned() {
		return this.pointsEarned;
	}

	// @return the graded status
	public boolean getHasBeenGraded() {
		return this.graded;
	}

	// @return the assignment percentage
	public double getPercentage() {
		return this.percentage;
	}

	// @param - the amount of points earned
	public void setPointsEarned(double pointsEarned) {
		if (pointsEarned > pointsPossible) {
			this.pointsEarned = this.pointsPossible;
			this.percentage = this.pointsEarned / pointsPossible * 100.0;
			this.graded = true;
		} else {
			this.pointsEarned = pointsEarned;
			this.percentage = pointsEarned / pointsPossible * 100.0;
			this.graded = true;
		}
	}

}
