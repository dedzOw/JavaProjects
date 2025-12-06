//Jonny Shank
import java.util.Scanner;

public class Homework_4 {

	public static void main(String[] args) {
		Scanner key = new Scanner(System.in);
		Homework_4 txt = new Homework_4();
		
		System.out.println("Enter distance in meteres.");
		double userMeter = key.nextDouble();
		
		
		//checks if user inputs negative number or not
		if(userMeter<0) {
			System.out.println("Invalid value. Exiting program.");
			System.exit(0);
		}
		
		while(true) {
			System.out.println("\n1. Convert to kilometers"
								+ "\n2. Convert to inches"
								+ "\n3. Convert to feet"
								+ "\n4. Quit the program"
								+ "\nEnter 1-4: ");
			int userSelect = key.nextInt();
			
			//checks what menu option the user chose and runs the method
			if (userSelect == 1) {
				txt.showKilometers(userMeter);
			} else if (userSelect == 2) {
				txt.showInches(userMeter);
			} else if (userSelect == 3) {
				txt.showFeet(userMeter);
			} else if (userSelect == 4) {
				System.out.println("Exiting program...");
				System.exit(0);
			} else {
				System.out.println("Invalid input. Exiting program");
				System.exit(0);
			}
		}
	}
	
	//creates a void for kilometers conversion and outputs it
	public void showKilometers(double userMeter) {
		double newKilometer = userMeter * 0.001;
		System.out.println(userMeter + " meters is " + newKilometer + " kilometers");
	}
	
	//creates a void for inches conversion and outputs it
	public void showInches(double userMeter) {
		double newInches = userMeter * 39.37;
		System.out.println(userMeter + " meters is " + newInches + " inches");
	}
	
	//creates a void for feet conversion and outputs it
	public void showFeet (double userMeter) {
		double newFeet = userMeter * 3.281;
		System.out.println(userMeter + " meters is " + newFeet + " feet");
	}

}
