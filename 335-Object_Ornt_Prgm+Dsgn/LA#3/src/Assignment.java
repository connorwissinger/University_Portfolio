public class Assignment {
	String name;
	double pointsPossible;
	double pointsEarned = 0.0;
	boolean graded = false;
	double percentage = 0.0;
	
	//constructor
	Assignment(String name, double pointsPossible) {
		this.name = name;
		this.pointsPossible = pointsPossible;
	}
	
	//getters and setters
	String getName() {
		return this.name;
	}
	
	void setName(String name) {
		this.name = name;
	}
	
	double getPointsPossible() {
		return this.pointsPossible;
	}
	
	void setPointsPossible(double ptsPossible) {
		this.pointsPossible = ptsPossible;
	}
	
	double getPointsEarned() {
		return this.pointsEarned;
	}
	
	boolean getHasBeenGraded() {
		return this.graded;
	}
	
	void setHasBeenGraded(boolean graded) {
		this.graded = graded;
	}
	
	double getPercentage() {
		return this.percentage;
	}
	
	void setPercentage(double percentage) {
		this.percentage = percentage;
	}
	
	void setPointsEarned(double pointsEarned) {
		if(pointsEarned > pointsPossible)
			this.pointsEarned = this.pointsPossible;
		this.pointsEarned = pointsEarned;
		this.percentage = pointsEarned/pointsPossible*100.0;
		this.graded = true;
	}
	
	//other methods
	boolean hasBeenGraded() {
		return this.graded;
	}
}
