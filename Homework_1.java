//Jonny Shank
import java.util.Scanner;

public class Homework_1 {

	public static void main(String[] args) {
		Scanner key = new Scanner(System.in);
		
		//Take in users first name
		System.out.println("Enter first name: ");
		String firstName = key.nextLine();
		
		//Takes in last name
		System.out.println("Enter last name: ");
		String lastName = key.nextLine();
		
		//Takes in users age
		System.out.println("Enter your age in numbers: ");
		int age = key.nextInt();
		key.nextLine();
		
		//receive user input for their major
		System.out.println("Enter your major: ");
		String userMajor = key.nextLine();
		
		//receive user input for their school year
		System.out.println("Enter school year: ");
		String schoolYear = key.nextLine();
		
		//receive current date in mm/dd/yyyy
		System.out.println("Enter your current date (mm/dd/yyyy): ");
		String currentDate = key.nextLine();

		String dateMonth = currentDate.substring(0,2);
		String dateDay = currentDate.substring(3,5);
		String dateYear = currentDate.substring(6,10);
		
		//asks for the users number 
		System.out.println("Enter your phone number without dashes: ");
		
		String phoneNum = key.nextLine();
		
		String num1 = phoneNum.substring(0,3);
		String num2 = phoneNum.substring(3,6);
		String num3 = phoneNum.substring(6,10);

		//System.out.println("European date format:" + dateDay + "/" + dateMonth + "/" + dateYear);
		
		//asks the user for 3 facts
		System.out.println("Where were you born? Enter: ");
		String birth = key.nextLine();
		System.out.println("What's your favorite food? Enter: ");
		String food = key.nextLine();
		System.out.println("What's your favorite show? Enter: ");
		String favShow = key.nextLine();
		
		//converts the year string into a year int
		int dateYearInt = Integer.parseInt(dateYear);
		int birthYear = (dateYearInt - age -1); 
		
		//Writes a little intro of the user
		System.out.println("Here is a short introductory of yourself!\n");
		
		System.out.println("Your name is " + firstName + " " + lastName + ". You were born in the year "
		+ birthYear + " in " + birth + ".\n Your favorite show is " + favShow + " and your favorite food is " 
		+ food + ".\n You are a " + schoolYear + " majoring in " + userMajor + ".\n You can be contacted through the number " 
		+ "(" + num1 + ")" + num2 + "-" + num3 + ". Have a gamecock day!");
		
		System.out.println("Document created on: " + dateDay + "/" + dateMonth + "/" + dateYear);
		
		
		
		
		
		
		
		
		

	}

}
