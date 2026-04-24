package week12;
import java.util.Scanner;
import java.util.InputMismatchException;

// This program allows the user to create a person and give them attributes.

class Person {
	String firstName;
	String lastName;
	String gender;
	double weight;
	String height;
	String ethnicGroup;
	String religion;

	public void print() {
		System.out.format("\nInformation about %s %s:\n", firstName, lastName);
		System.out.println("Gender: " + gender);
		System.out.println("Weight: " + weight);
		System.out.println("Height: " + height);
		System.out.println("Ethnic Group: " + ethnicGroup);
		System.out.println("Religion: " + religion);
	}
}

public class PersonInfoAPP {
	static Scanner userinput = new Scanner(System.in);
	
	// Method for trapping InputMismatchException error on doubles:
	static double doubleTry(String message) {
		double response;
		while (true) {
			try {
				System.out.print(message);
				response = userinput.nextDouble();
				userinput.nextLine();
				return response;
			} catch (InputMismatchException e) {
				System.out.println("Please enter a valid number.");
				userinput.nextLine();
				continue;
			}
		}
	}

	public static void main(String[] args) {
		// Tell the user what the program does:
		System.out.println("This program allows you to create a person and give them attributes.");
		
		// Create a new person:
		Person person1 = new Person();
		
		// Have them enter attributes:
		System.out.println("\nEnter the following information about person 1:\n");
		System.out.print("First Name: ");
		person1.firstName = userinput.nextLine();
		System.out.print("Last Name: ");
		person1.lastName = userinput.nextLine();
		System.out.print("Gender: ");
		person1.gender = userinput.nextLine();
		person1.weight = doubleTry("Weight (lbs): ");
		System.out.print("Height (ex 5ft 5in): ");
		person1.height = userinput.nextLine();
		System.out.print("Ethnic Group: ");
		person1.ethnicGroup = userinput.nextLine();
		System.out.print("Religion: ");
		person1.religion = userinput.nextLine();
		
		// Print the person: 
		person1.print();

	}

}
