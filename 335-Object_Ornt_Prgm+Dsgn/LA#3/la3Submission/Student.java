// Arsha Wissinger
// This class is used to represent a student object holding information
// such as the students first, last, and preferred names. A students birth date
// their class standing, their gpa, and the courses they are taking.

import java.util.Calendar;
import java.util.Date;
import java.util.ArrayList;

public class Student implements Comparable<Student> {
	private String firstName;
	private String lastName;
	private String preferredName;
	private Calendar birthDate = Calendar.getInstance();
	private String classStanding;
	private ArrayList<Course> courses = new ArrayList<Course>();
	private double gpa;

	// constructor
	public Student(String firstName, String lastName, Date birthDate, String standing) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.birthDate.setTime(birthDate);
		this.classStanding = standing;
	}

	// getters and setters
	public void setClassStanding(String classStanding) {
		this.classStanding = classStanding;
	}

	// @return the students arraylist of courses
	public ArrayList<Course> getCourses() {
		ArrayList<Course> copy = new ArrayList<Course>();
		for (Course course : courses) {
			copy.add(course);
		}
		return copy;
	}

	// @return list of completed courses
	public ArrayList<Course> getCompletedCourses() {
		ArrayList<Course> returnList = new ArrayList<Course>();
		for (Course course : courses) {
			if (course.getIsCompleted() == true) {
				returnList.add(course);
			}
		}
		return returnList;
	}

	// @return list of uncompleted courses
	public ArrayList<Course> getCurrentCourses() {
		ArrayList<Course> returnList = new ArrayList<Course>();
		for (Course course : courses) {
			if (course.getIsCompleted() == false) {
				returnList.add(course);
			}
		}
		return returnList;
	}

	// @return the students class standing
	public String getClassStanding() {
		return this.classStanding;
	}

	// @param - the students first name
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	// @param - the students last name
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	// @param - the students preferred name
	public void setPreferredName(String preferredName) {
		this.preferredName = preferredName;
	}

	// @return the students age
	public int getAge() {
		Calendar a = Calendar.getInstance();
		return (a.get(Calendar.YEAR) - this.birthDate.get(Calendar.YEAR));
	}

	// @return the students birth date
	public Calendar getBirthDate() {
		return birthDate;
	}

	// @return the students first name
	public String getFirstName() {
		return this.firstName;
	}

	// @return the students last name
	public String getLastName() {
		return this.lastName;
	}

	// @return the students preferred name
	public String getPreferredName() {
		return this.preferredName;
	}

	// @return the students gpa
	public double getGpa() {
		return gpa;
	}

	// other methods
	// calculates the GPA of a student using their course grades
	public void calculateGpa() {
		int totalCredits = 0;
		double totalPoints = 0.0;
		for (Course course : courses) {
			if (course.getIsCompleted()) {
				totalCredits += course.getCreditHours();
				char grade = course.getLetterGrade();
				if (grade == 'A') {
					totalPoints += course.getCreditHours() * 4.0;
				} else if (grade == 'B') {
					totalPoints += course.getCreditHours() * 3.0;
				} else if (grade == 'C') {
					totalPoints += course.getCreditHours() * 2.0;
				} else if (grade == 'D') {
					totalPoints += course.getCreditHours() * 1.0;
				} else
					totalPoints += course.getCreditHours() * 0.0;
			}
		}
		this.gpa = totalPoints / totalCredits;
	}

	// compares two students by last name, then first name, then age
	// @param other - the alternate student for comparison
	// @return -1 if the first student is smaller than the second, 1 if larger, and
	// 0 if equal
	public int compareTo(Student other) {
		if (this.lastName == other.getLastName()) {
			if (this.firstName == other.getFirstName()) {
				int comp = this.getAge() - other.getAge();
				if (comp > 0)
					return 1;
				if (comp == 0)
					return 0;
				if (comp < 0) {
					return -1;
				}
			} else {
				int a = this.firstName.compareTo(other.getFirstName());
				if (a > 0) {
					return 1;
				} else if (a == 0) {
					return 0;
				} else {
					return -1;
				}
			}
		} else {
			int b = this.lastName.compareTo(other.getLastName());
			if (b > 0) {
				return 1;
			} else if (b == 0) {
				return 0;
			} else {
				return -1;
			}
		}
		return 0;
	}

	// @param - c the course that we will be adding to our list
	public void addCourse(Course c) {
		if (c != null) {
			this.courses.add(c);
		}
	}
}
