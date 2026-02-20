import java.util.Calendar;
import java.util.Date;
import java.util.ArrayList;

public class Student implements Comparable<Student> {
	private String firstName;
	private String lastName;
	private String preferredName;
	private int age;
	private Calendar birthDate = Calendar.getInstance();
	private String classStanding;
	private ArrayList<Course> courses = new ArrayList<Course>();
	private double gpa;
	
	//constructor
	public Student(String firstName, String lastName, int age, Date birthDate, String standing) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.age = age;
		this.birthDate.setTime(birthDate);
		this.classStanding = standing;
	}
	
	//getters and setters
	public String getClassStanding() {
		return classStanding;
	}

	public void setClassStanding(String classStanding) {
		this.classStanding = classStanding;
	}

	public ArrayList<Course> getCourses() {
		return courses;
	}

	public void setCourses(ArrayList<Course> courses) {
		this.courses = courses;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public void setPreferredName(String preferredName) {
		this.preferredName = preferredName;
	}

	public void setAge(int age) {
		this.age = age;
	}
	
	public int getAge() {
		return this.age;
	}
	
	public Calendar getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(Calendar birthDate) {
		this.birthDate = birthDate;
	}

	public String getFirstName() {
		return this.firstName;
	}
	
	public String getLastName() {
		return this.lastName;
	}
	
	public String getPreferredName() {
		return this.preferredName;
	}
	
	public double getGpa() {
		return gpa;
	}

	public void setGpa(double gpa) {
		this.gpa = gpa;
	}
	
	//other methods
	public void calculateGpa() {
		int totalCredits = 0;
		double totalPoints = 0.0;
		for(Course course : courses) {
			if(course.isCompleted()) {
				totalCredits += course.getCreditHours();
				char grade = course.getLetterGrade();
				if(grade == 'A') {
					totalPoints += course.getCreditHours()*4.0;
				} else if(grade == 'B') {
					totalPoints += course.getCreditHours()*3.0;
				} else if(grade == 'C') {
					totalPoints += course.getCreditHours()*2.0;
				} else if(grade == 'D') {
					totalPoints += course.getCreditHours()*1.0;
				} else
					totalPoints += course.getCreditHours()*0.0;
			}
		}
		this.gpa = totalPoints/totalCredits;
	}
	
	public int compareTo(Student other) {
		int comp = this.age - other.getAge();
		if(comp == 0)
			comp = this.firstName.compareTo(other.firstName);
		if(comp == 0)
			comp = this.lastName.compareTo(other.lastName);
		return comp;
	}
	
	public ArrayList<Assignment> getAssignments(String course) {
		for(Course c : courses) {
			if(c.getCourseNum().equals(course))
				return c.getAssignments();
		}
		return null;
	}
	
	public void addCourse(Course c) {
		this.courses.add(c);
	}
}
