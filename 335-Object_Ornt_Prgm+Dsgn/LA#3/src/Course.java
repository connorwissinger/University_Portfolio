import java.util.ArrayList;
import java.util.Comparator;

public class Course implements Comparable<Course> {
	private static int compareMethod;
	public String courseNum;
	public ArrayList<Assignment> assignments = new ArrayList<Assignment>();
	public String sem;
	public String year;
	public int creditHours;
	public boolean isCompleted = false;
	public double percentage = 0.0;
	public char letterGrade;
	
	//constructor
	public Course (String courseNum, String sem, String year, int credits) {
		this.courseNum = courseNum;
		this.sem = sem;
		this.year = year;
		this.creditHours = credits;
	}

	//getters and setters
	public String getCourseNum() {
		return this.courseNum;
	}
	
	public void setCourseNum(String courseNum) {
		this.courseNum = courseNum;
	}
	
	public ArrayList<Assignment> getAssignments() {
		return this.assignments;
	}
	
	public void setAssignments(ArrayList<Assignment> assignments) {
		this.assignments = assignments;
	}
	
	public String getSemester() {
		return this.sem;
	}
	
	public void setSemester(String sem) {
		this.sem = sem;
	}
	
	public String getYear() {
		return this.year;
	}
	
	public void setYear(String yr) {
		this.year = yr;
	}
	
	public int getCreditHours() {
		return this.creditHours;
	}
	
	public void setCreditHours(int credits) {
		this.creditHours = credits;
	}
	
	public boolean getIsCompleted() {
		return this.isCompleted;
	}
	
	public void setIsCompleted(boolean isCompleted) {
		this.isCompleted = isCompleted;
	}
	
	public double getPercentage() {
		return this.percentage;
	}
	
	public void setPercentage(double percentage) {
		this.percentage = percentage;
	}
	
	public char getLetterGrade() {
		return this.letterGrade;
	}
	
	public void setLetterGrade(char letterGrade) {
		this.letterGrade = letterGrade;
	}
	
	//other methods
	
	public void calculatePercentage() {
		double pointsPossible = 0.0;
		double pointsEarned = 0.0;
		for(Assignment assignment : assignments) {
			if(assignment.hasBeenGraded()) {
				pointsPossible += assignment.pointsPossible;
				pointsEarned += assignment.getPointsEarned();
			}
		}
		this.percentage = pointsEarned/pointsPossible * 100.0;
	}
	
	public void calculateLetterGrade() {
		this.calculatePercentage();
		if(percentage <= 60.0)
			this.letterGrade = 'E';
		else if(percentage <= 70.0)
			this.letterGrade = 'D';
		else if(percentage <= 80.0)
			this.letterGrade = 'C';
		else if(percentage <= 90.0)
			this.letterGrade = 'B';
		else
			this.letterGrade = 'A';
	}
	
	public boolean isCompleted() {
		return this.isCompleted;
	}
	
	public void setToCompleted() {
		this.isCompleted = true;
	}
	
	public static void setCompareMethod(int compMethod) throws NotAValidCompareOptionException {
		if(compMethod != 0 && compMethod != 1) {
			throw new NotAValidCompareOptionException();
		}
		Course.compareMethod = compMethod;
	}
	
	public int compareTo(Course other) {
		if(compareMethod == 0) {
			return this.courseNum.compareTo(other.courseNum);
		} else if(compareMethod == 1) {
			int ret = this.year.compareTo(other.year);
			if(ret == 0)
				ret = this.sem.compareTo(other.sem);
			return ret;
		}
		return 0;
	}
	
	public void addAssignment(Assignment a) {
		this.assignments.add(a);
	}
}
