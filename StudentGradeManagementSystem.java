import java.util.ArrayList;
import java.util.Scanner;

// simple student class to hold name + marks
class Student {
	String name;
	int marks;

	Student(String name, int marks) {
		this.name = name;
		this.marks = marks;
	}
}

public class StudentGradeManagementSystem {

	static ArrayList<Student> students = new ArrayList<>();
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		int choice = 0;

		while (choice != 5) {
			System.out.println("\n--- Student Grade Management ---");
			System.out.println("1. Add Student");
			System.out.println("2. View Students");
			System.out.println("3. Stats");
			System.out.println("4. Search");
			System.out.println("5. Exit");
			System.out.print("Choice: ");

			
			choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {
				case 1 -> addStudent();
				case 2 -> viewStudents();
				case 3 -> showStats();
				case 4 -> searchStudent();
				case 5 -> System.out.println("Bye!");
				default -> System.out.println("Invalid, try again");
			}
		}
	}

	static void addStudent() {
		System.out.print("Name: ");
		String name = sc.nextLine();
		System.out.print("Marks: ");
		int marks = sc.nextInt();
		sc.nextLine(); // consume newline, always forget this lol

		students.add(new Student(name, marks));
		System.out.println("Added!");
	}

	static void viewStudents() {
		if (students.isEmpty()) {
			System.out.println("No students yet.");
			return;
		}

		System.out.println("\nName\t\tMarks\tGrade");
		System.out.println("----\t\t-----\t-----");
		for (Student s : students) {
			System.out.println(s.name + "\t\t" + s.marks + "\t" + getGrade(s.marks));
		}
	}

	// quick helper - returns letter grade
	static String getGrade(int marks) {
		if (marks >= 90) return "A+";
		if (marks >= 80) return "A";
		if (marks >= 70) return "B";
		if (marks >= 60) return "C";
		if (marks >= 50) return "D";
		return "F";
	}

	static void showStats() {
		if (students.isEmpty()) {
			System.out.println("Nothing to calculate.");
			return;
		}

		int total = 0;
		int high = students.get(0).marks;
		int low = students.get(0).marks;
		String topStudent = students.get(0).name;

		for (Student s : students) {
			total += s.marks;
			if (s.marks > high) {
				high = s.marks;
				topStudent = s.name; // track who got highest
			}
			if (s.marks < low) low = s.marks;
		}

		double avg = (double) total / students.size();

		System.out.println("\n-- Stats --");
		System.out.printf("Average : %.2f%n", avg);
		System.out.println("Highest : " + high + " (" + topStudent + ")");
		System.out.println("Lowest  : " + low);
		System.out.println("Total students: " + students.size());
	}

	static void searchStudent() {
		System.out.print("Enter name: ");
		String query = sc.nextLine().trim();

		for (Student s : students) {
			if (s.name.equalsIgnoreCase(query)) {
				System.out.println("\nFound: " + s.name);
				System.out.println("Marks : " + s.marks);
				System.out.println("Grade : " + getGrade(s.marks));
				return;
			}
		}
		System.out.println("Student not found.");
	}
}