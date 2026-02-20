// Arsha Wissinger
// This file is used to test the implementations of Assignment.java, Course.java, and Student.java.

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.Calendar;

import org.junit.jupiter.api.Test;

public class StudentTest {

	@Test
	public void testAssignment() {
		Assignment testAssignment = new Assignment("Homework 3", 100.00);
		assertEquals(testAssignment.getName(), "Homework 3");
		assertEquals(testAssignment.getPointsPossible(), 100.00);
		testAssignment.setPointsEarned(95.00);
		assertEquals(testAssignment.getPointsEarned(), 95.00);
		assertEquals(testAssignment.getHasBeenGraded(), true);
		assertEquals(testAssignment.getPercentage(), 95.00);
		testAssignment.setPointsEarned(105.00);
		testAssignment.setPointsEarned(100.00);
	}

	@Test
	public void testCourseGetters() {
		Course course = new Course("CSC 335", "Fall", "2024", 4);
		assertEquals(course.getCreditHours(), 4);
		course.setIsCompleted();
		assertEquals(course.getIsCompleted(), true);
	}

	@Test
	public void testCourseCalculateGrade() {
		Course courseOne = new Course("CSC 335", "Fall", "2024", 4);
		Course courseTwo = new Course("CSC 345", "Fall", "2024", 4);
		Course courseThree = new Course("CSC 380", "Fall", "2024", 4);
		Course courseFour = new Course("CSC 210", "Spring", "2024", 4);
		Course courseFive = new Course("CSC 110", "Fall", "2022", 4);
		Course courseSix = new Course("CSC 120", "Spring", "2022", 4);
		Assignment one = new Assignment("Homework 1", 100);
		Assignment two = new Assignment("Homework 2", 100);
		Assignment three = new Assignment("Homework 3", 100);
		Assignment four = new Assignment("Homework 4", 100);
		Assignment five = new Assignment("Homework 5", 100);
		Assignment six = new Assignment("Homework 6", 100);
		Assignment seven = null;

		one.setPointsEarned(50);
		courseOne.addAssignment(one);
		courseOne.calculateLetterGrade();
		assertEquals(courseOne.getPercentage(), 50.00);
		assertEquals(courseOne.getLetterGrade(), 'E');
		courseOne.addAssignment(seven);

		courseTwo.addAssignment(two);
		courseTwo.calculateLetterGrade();
		two.setPointsEarned(60);
		courseTwo.calculateLetterGrade();

		three.setPointsEarned(70);
		courseThree.addAssignment(three);
		courseThree.calculateLetterGrade();

		four.setPointsEarned(80);
		courseFour.addAssignment(four);
		courseFour.calculateLetterGrade();

		five.setPointsEarned(90);
		courseFive.addAssignment(five);
		courseFive.calculateLetterGrade();

		six.setPointsEarned(100);
		courseSix.addAssignment(six);
		courseSix.calculateLetterGrade();
	}

	@Test
	public void testCourseCompare() {
		Course courseOne = new Course("CSC 335", "Fall", "2024", 4);
		Course courseTwo = new Course("CSC 345", "Summer", "2024", 4);
		Course courseThree = new Course("CSC 380", "Spring", "2024", 4);
		Course courseFour = new Course("CSC 335", "Fall", "2023", 4);

		try {
			Course.setCompareMethod(0);
		} catch (NotAValidCompareOptionException e) {
			e.printStackTrace();
		}

		assertThrows(NotAValidCompareOptionException.class, () -> Course.setCompareMethod(16));
		assertEquals(courseOne.compareTo(courseTwo), -1);

		try {
			Course.setCompareMethod(1);
		} catch (NotAValidCompareOptionException e) {
			e.printStackTrace();
		}

		assertEquals(courseOne.compareTo(courseTwo), 1);
		assertEquals(courseOne.compareTo(courseThree), 1);
		assertEquals(courseOne.compareTo(courseOne), 0);

		assertEquals(courseTwo.compareTo(courseTwo), 0);
		assertEquals(courseTwo.compareTo(courseThree), 1);
		assertEquals(courseTwo.compareTo(courseOne), -1);

		assertEquals(courseThree.compareTo(courseTwo), -1);
		assertEquals(courseThree.compareTo(courseThree), 0);
		assertEquals(courseThree.compareTo(courseOne), -1);

		assertEquals(courseOne.compareTo(courseFour), 1);
		assertEquals(courseFour.compareTo(courseOne), -1);
		assertEquals(courseFour.compareTo(courseFour), 0);
	}

	@Test
	public void testStudentGetters() {
		Calendar date = Calendar.getInstance();
		date.set(Calendar.YEAR, 2000);
		date.set(Calendar.MONTH, 1);
		date.set(Calendar.DAY_OF_MONTH, 1);
		Student student = new Student("Jon", "Snow", date.getTime(), "Freshman");

		assertEquals(student.getAge(), 24);
		student.setClassStanding("Sophomore");
		assertEquals(student.getClassStanding(), "Sophomore");
		student.setFirstName("Frodo");
		student.setLastName("Baggins");
		assertEquals(student.getFirstName(), "Frodo");
		assertEquals(student.getLastName(), "Baggins");
		assertEquals(student.getBirthDate().getTime(), date.getTime());
		student.setPreferredName("Ringbearer");
		assertEquals(student.getPreferredName(), "Ringbearer");

		Course courseOne = new Course("CSC 335", "Fall", "2024", 4);
		Course courseTwo = new Course("CSC 345", "Summer", "2024", 4);
		courseTwo.setIsCompleted();
		student.addCourse(courseOne);
		ArrayList<Course> courses = new ArrayList<Course>();
		assertEquals(student.getCurrentCourses().size(), 1);
		courseTwo.setIsCompleted();
		student.addCourse(courseTwo);
		courses.add(courseTwo);
		assertEquals(student.getCompletedCourses(), courses);
		courses.add(courseOne);
		assertEquals(student.getCourses().size(), courses.size());
	}

	@Test
	public void testStudentGpa() {
		Calendar date = Calendar.getInstance();
		date.set(Calendar.YEAR, 2000);
		date.set(Calendar.MONTH, 1);
		date.set(Calendar.DAY_OF_MONTH, 1);
		Student student = new Student("Jon", "Snow", date.getTime(), "Freshman");

		Calendar altDate = Calendar.getInstance();
		date.set(Calendar.YEAR, 1995);
		date.set(Calendar.MONTH, 12);
		date.set(Calendar.DAY_OF_MONTH, 25);
		Student altStudent = new Student("Bilbo", "Baggins", altDate.getTime(), "Senior");

		ArrayList<Course> courses = new ArrayList<Course>();
		assertEquals(student.getCourses(), courses);

		Course courseOne = new Course("CSC 335", "Fall", "2024", 4);
		Course courseTwo = new Course("CSC 345", "Fall", "2024", 4);
		Course courseThree = new Course("CSC 380", "Fall", "2024", 4);
		Course courseFour = new Course("CSC 210", "Spring", "2024", 4);

		Assignment one = new Assignment("Homework 1", 100);
		Assignment two = new Assignment("Homework 2", 100);
		Assignment three = new Assignment("Homework 3", 100);
		Assignment four = new Assignment("Homework 4", 100);
		one.setPointsEarned(90);
		two.setPointsEarned(80);
		three.setPointsEarned(70);
		four.setPointsEarned(60);

		courseOne.addAssignment(one);
		courseOne.setIsCompleted();
		courseOne.calculateLetterGrade();
		student.addCourse(courseOne);
		student.calculateGpa();

		courseTwo.addAssignment(two);
		courseTwo.calculateLetterGrade();
		courseTwo.setIsCompleted();
		courseThree.addAssignment(three);
		courseThree.calculateLetterGrade();
		courseThree.setIsCompleted();
		courseFour.addAssignment(four);
		courseFour.calculateLetterGrade();
		courseFour.setIsCompleted();
		altStudent.addCourse(courseTwo);
		altStudent.addCourse(courseThree);
		altStudent.addCourse(courseFour);
		altStudent.calculateGpa();
		assertEquals(altStudent.getGpa(), 1);

		Course seven = null;
		student.addCourse(seven);
	}

	@Test
	public void testStudentCompare() {
		Calendar date = Calendar.getInstance();
		date.set(Calendar.YEAR, 2000);
		date.set(Calendar.MONTH, 1);
		date.set(Calendar.DAY_OF_MONTH, 1);
		Student student = new Student("Jon", "Snow", date.getTime(), "Freshman");

		Calendar altDate = Calendar.getInstance();
		date.set(Calendar.YEAR, 1995);
		date.set(Calendar.MONTH, 12);
		date.set(Calendar.DAY_OF_MONTH, 25);
		Student altStudent = new Student("Bilbo", "Baggins", altDate.getTime(), "Senior");

		Calendar thirdDate = Calendar.getInstance();
		date.set(Calendar.YEAR, 2005);
		date.set(Calendar.MONTH, 12);
		date.set(Calendar.DAY_OF_MONTH, 25);
		Student thirdStudent = new Student("Frodo", "Baggins", thirdDate.getTime(), "Senior");

		Calendar fourthDate = Calendar.getInstance();
		date.set(Calendar.YEAR, 1800);
		date.set(Calendar.MONTH, 12);
		date.set(Calendar.DAY_OF_MONTH, 25);
		Student fourthStudent = new Student("Frodo", "Took", fourthDate.getTime(), "Senior");

		assertEquals(student.compareTo(altStudent), 1);
		assertEquals(altStudent.compareTo(thirdStudent), -1);
		assertEquals(thirdStudent.compareTo(thirdStudent), 0);
		assertEquals(thirdStudent.compareTo(fourthStudent), -1);

	}
}
