//Jonny Shank
import java.util.Scanner;
import java.util.Random;

public class RockPaperScissors {

	public static void main(String[] args) {
		Scanner key = new Scanner(System.in);
		Random r = new Random();
		
		System.out.println("Welcome to the ultimate battle of Rock, Paper, Scissors! You will play a game best 2 out of 3. "
				+ "\nTo play, simply enter 'rock', 'paper', or 'scissors'.");
		
		boolean restart = true;
		
		//Allows the game to be reset and replayed.
		while(restart) {
		int userWins = 0;
		int roboWins = 0;
		int roundCount = 0;
		
		//checks to see if 3 rounds has been played yet
		while(roundCount<3) {
		System.out.println("Input your move:");
		String userChoice = key.next();
		
		//Used to generate a random choice of rock, paper, or scissors
		int roboRandom = r.nextInt(3); //0 1 2 
		
		String robotChoice = "";
		switch(roboRandom)
		{
		case 0:
			robotChoice = "Rock";
			break;
		case 1:
			robotChoice = "Paper";
			break;
		case 2:
			robotChoice = "Scissors";
			break;
		}
		
		System.out.println("You have chosen: " + userChoice);
		System.out.println("Computer has chosen: " + robotChoice);
		
		//checks if the user's input choice beat the computers.
		if(userChoice.equalsIgnoreCase(robotChoice)) {
			System.out.println("It's a tie.");
			roundCount++;
		} else if ((userChoice.equalsIgnoreCase("rock") && robotChoice.equalsIgnoreCase("scissors"))||
					(userChoice.equalsIgnoreCase("paper") && robotChoice.equalsIgnoreCase("rock")) ||
					(userChoice.equalsIgnoreCase("scissors") && robotChoice.equalsIgnoreCase("paper"))) {
			System.out.println("You win!");
			userWins++;
			roundCount++;
		} else if ((userChoice.equalsIgnoreCase("rock") && robotChoice.equalsIgnoreCase("paper"))||
					(userChoice.equalsIgnoreCase("paper") && robotChoice.equalsIgnoreCase("scissors")) ||
					(userChoice.equalsIgnoreCase("scissors") && robotChoice.equalsIgnoreCase("rock"))){
			System.out.println("Computer Wins!");
			roboWins++;
			roundCount++;
		}
		
		//check if the user inputs an invalid input, giving the computer a point.
		if (!userChoice.equalsIgnoreCase("rock")&& !userChoice.equalsIgnoreCase("paper") && !userChoice.equalsIgnoreCase("scissors")){
			System.out.println("Invalid input. Computer gains 1 point.");
			roboWins++;
			roundCount++;
		}
		System.out.println("Current Score\n You: " + userWins + "\nComputer: " + roboWins);
		
		}
		
		//checks the score and displays who wins
		if(userWins>roboWins) {
			System.out.println("You beat the computer!");
		} else if (roboWins > userWins) {
			System.out.println("The computer has beaten you!");
		} else if (roboWins == userWins) {
			System.out.println("You and the Computer has tied!");
		}
		
		//Checks if the user wants to play another match with the computer. 
		//Checks their input then converts to boolean and helps the while loop decide whether to restart or not.
		System.out.println("\nWould you like a rematch? (Type 'yes' or 'no')");
		String rematch = key.next();
		if(rematch.equalsIgnoreCase("yes")) {
			System.out.println("Game restarting...");
		} else if (rematch.equalsIgnoreCase("no")) {
			System.out.println("Game will now be shutting down...");
			restart = false;

		} else {
			System.out.println("Invalid input. Game will now shut down.");
			System.exit(0);
		}

	}

		
		

	}
}
