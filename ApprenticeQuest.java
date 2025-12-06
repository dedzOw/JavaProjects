//Jonny Shank
import java.util.Scanner;
public class ApprenticeQuest {

	public static void main(String[] args) {
		Scanner key = new Scanner(System.in);
		
		//Intro to the game
		System.out.println("Welcome to the epic adventures of Apprentice Quest!\n");
		System.out.println("You are an apprentice of the great Wizard of Khan. To impress your master, you are sent on an epic"
				+ " quest \nto find a hidden Kyber Orb among the Woodlands of Death. Survive this adventure and find this orb to become a top apprentice. \n\nGOOD LUCK. ");
		
		System.out.println("To make choices, enter the number that is listed for the option, unless new instructions are given.");
		
		System.out.println("\nYou contemplate where you shall head for your new journey.\n");
		
		//First path
		System.out.println("1. Change your mind and cancel your journey. \n2. Use a teleport orb and directly teleport to into the heart of the Woodlands of Death. \n3. You dawn your gear and prepare for a long hike along the trails of Galsnor.");
		
		String response = key.next();
		
		if(response.equals("1")) {
			System.out.println("You end up disappointing your master and he you smites into dust. (ENDING 1/10)");
			System.exit(0);
		} else if (response.equals("2")) {
			System.out.println("You ended up teleporting directly into the cave of an owlbear. It devours you in an instant.  (ENDING 2/10)");
			System.exit(0);
		} else if (response.equals("3")) {
			System.out.println("You bring all your paraphernalia and walk along the trail for 3 days and 3 nights, finally you reach your destination.");
		} else {
			System.out.println("Input Error, restart game.");
			System.exit(0);
		}
		
		//second path
		System.out.println("Now reaching the entrance into the Woodlands you contemplate the best way to reach the core and retrieve the Kyber Orb.\n");
		System.out.println("1. You decide no plan was needed and ventured straight into the Woodland.");
		System.out.println("2. You try and use a flying spell and glide into the Woodlands from above.");
		System.out.println("3. You decide that a teleportation spell was the right call.");
		
		String response2 = key.next();
		
		if (response2.equals("1")) {
			System.out.println("After several hours of walking, you discover a little hut. You contemplate what you should do.");
		} else if(response2.equals("2")) {
			System.out.println("You burst into the air and slowly glide down towards the inner sections of the woods. Suddenly a hawk flies by and startles you. You lose balance and crash into the woods. Never to be seen again. (ENDING 3/10) ");
			System.exit(0);
		} else if(response2.equals("3")) {
			System.out.println("Casting the spell, you teleport next to a large tree, looking around, you spot a little hut. You contemplate what you should do.");
		} else {
			System.out.println("Input Error, restart game.");
			System.exit(0);
		}
		
		//third path
		System.out.println("\n1. You decide it was best not to enter the hut.");
		System.out.println("2. You reckon a little guidance wouldn’t hurt and enter the hut.");
		
		String response3 = key.next();
		
		if(response3.equals("1")) {
			System.out.println("You continue to wander past the hut, following the trails of the endless trees that expand across your field of view. Eventually the sun goes down and you are consumed in the darkness. The Woodlands can be unforgiving, especially to those in the dark. Your master never hears from you again. (ENDING 4/10)");
			System.exit(0);
		} else if (response3.equals("2")) {
			System.out.println("You knock on the door and announce your presence. A little green man opens and asks why you disturb him. You explain your situation, and he invites you in.");
		} else {
			System.out.println("Input Error, restart game.");
			System.exit(0);
		}
		
		//fourth path
		System.out.println("“So, you need some directions, eh? What are you here in these parts of the Woodlands for anyways?”");
		System.out.println("\n1. You tell him about your quest for the Kyber Orb.");
		System.out.println("2. You lie about your purpose here.");
		
		String response4 = key.next();
		
		if(response4.equals("1")) {
			System.out.println("He realizes that you are an apprentice of the Great Wizard of Khan. “So, Khan’s little student, eh? I see.”  He gives you a torch and explains the path you shall take to find the temple the Orb would be kept in, warning you to stay out of the darkness.");
		} else if (response4.equals("2")) {
			System.out.println("The Green mans smile quickly fades. “So, you lie, eh? I can smell that lie right out of your mouth.” He kicks you out without hesitation. You wander into the Woodlands once again. The sun goes down, and it brings a shiver across your body. The darkness consumes you. Your master never hears from you again. (ENDING 5/10)");
			System.exit(0);
		} else {
			System.out.println("Input Error, restart game.");
			System.exit(0);
		}
		
		//green man number input mini game, checking for amount of coins the user inputs. 
		System.out.println("\nHe asks before you leave that you’d do him a favor and donate some gold coins for his knowledge and guidance. You check your satchel and realize you only have 20 coins. You now contemplate how much to give him. (Enter the number of coins you will give)");
		
		int goldCoins = key.nextInt();
		
		if(goldCoins == 20) {
			System.out.println("The green man realizes you gave him all of your coins; he is ecstatic and is extremely happy about your decision. He shakes your hand and shows you out, giving you one last piece of advice about staying away from blue doors.");
		} else if (goldCoins>20) {
			System.out.println("You do not have more than 20 coins. Restart the game and try again.");
			System.exit(0);
		} 
		else if (goldCoins >=10) {
			System.out.println("He smiles and takes the coins. Showing you the door and wishing you good luck on your journey.");
		} else if (goldCoins >=4) {
			System.out.println("You hand him a batch of coins, and he smiles, then he realizes you had much more left in your satchel. He becomes noticeably irritated and shows you the door, then slams it on you.");
		} else if (goldCoins >= 0) {
			System.out.println("He sees that you barely took out any coins from your satchel and stares you down. He takes the torch back from you and proceeds to kick you out. You wander deep into the Woodlands, a little regretful of your actions. The chill of the night overtakes you, and you vanish into the darkness, never to be heard from again. (CHEAPSKATE ENDING)");
			System.exit(0);
		}
		
		System.out.println("\nYou head towards the east like he told you. ");
		
		
		//fifth path, double valid path of 'left' or 'right'
		System.out.println("\nThe sun falls below the horizon, and a chill takes over your body. You light the torch the green man so generously gave you, remembering his warnings about never staying in the dark for too long. You continue to wander down south till you see a dark silhouette of a large castle-like structure appear from the darkness. You can sense the presence of the orb. Entering the fortress, you are face to face with a split path. Either head down the left hallway where a red carpet extends down into the darkness, or the right hallway, where a blue carpet extends to a glowing door.");
		
		System.out.println("\n- You turn left (Enter 'left')");
		System.out.println("- You turn Right (Enter 'right')");
		
		String response5 = key.next();
		
		if(response5.equalsIgnoreCase("left")) {
			System.out.println("You walk down the left hallway, your torch illuminating the seemingly endless amount of darkness. Eventually, you hit the end of the hallway, and a great oak door is in front of you. You contemplate if you should head back the other way or open the door.");
			System.out.println("\n1. Open the door. \n2. Turn back.");
			//path inside a path, turn back and end game or continue to next path
			
			String responseDoor = key.next();
			
			if(responseDoor.equals("1")) {
				System.out.println("You push open the door and are greeted with a warm blue glow. The Kyber Orb is caged in a blue looking cell of sorts.");
			} else if (responseDoor.equals("2")) {
				System.out.println("You decide against opening the door and turn back towards other direction. You approach the glowing blue door on the right side of the hallway a push it open. There you see a vast empty void of blue, with the sprinkle of clouds across the horizon. You step forward into the room, as the door behind you slams shut. You realize that blue and white will be the last colors you will ever see. (ENDING 6/10)");
				System.exit(0);
			} else {
				System.out.println("Input Error, restart game.");
				System.exit(0);
			}
			
		} else if (response5.equalsIgnoreCase("right")) {
			System.out.println("You walk down the blue path towards the slight light blue glow ahead. There you find a strange glowing door. You contemplate if you should head back the other way or open the door.");
			System.out.println("\n1. Open the door. \n2. Turn back.");
			
			String responseDoor2 = key.next();
			
			if(responseDoor2.equals("1")) {
				System.out.println("You push open the door. There you see a vast empty void of blue, with the sprinkle of clouds across the horizon. You step forward into the room, as the door behind you slams shut. You realize that blue and white will be the last colors you will ever see. (ENDING 7/10)");
				System.exit(0);
			} else if(responseDoor2.equals("2")) {
				System.out.println("You decide against opening the suspiciously glowing door and turn back towards the other end of the hallway. Though the walk felt endless, you eventually reach a great oak door, opening it, you are greeted with a warm blue glow. The Kyber Orb is caged in a blue looking cell of sorts.");
			} else {
				System.out.println("Input Error, restart game.");
				System.exit(0);
			}
		} else {
			System.out.println("Input Error, restart game.");
			System.exit(0);
		}
		
		//riddle section 1 answer = 3
		System.out.println("Now tasked with the thought of how you should open such a door, you walk towards the caged Orb, noticing a sign saying, “Those who crave power, earn it. Solve this riddle and the Orb is yours.” The riddle is as follows: An Orc gathers one dozen whooster eggs. As he returns to his tribe, all but three eggs break. How many eggs are left unbroken? (Enter a number)");
		
		String riddleResponse = key.next();
		
		//riddle section 2 answer = 290
		System.out.println("A second riddle is scribed under stating: \nThe grand wizard was 220 years old, his apprentice was half his age. If the grand wizard was 400 years old, how old is his apprentice? (Enter a number) ");
		
		String riddleResponse2 = key.next();
		
		//boolean that checks both answers to the riddle were valid, if not, the user loses the game.
		if(riddleResponse.equals("3")&&(riddleResponse2.equals("290"))) {
			System.out.println("The room suddenly begins to shake. Then a bright flash of green appears from the cage. The cage’s barrier vanishes. You reach your hand over and grab the orb, storing it in your satchel. ");
		} else {
			System.out.println("The room suddenly begins to shake, you wonder if your answers were correct. Just as you think you’ve beaten the riddle, the room collapses on you, leaving you in an unrecoverable state. (ENDING 8/10)");
			System.exit(0);
		}
		
		//final path with all the final endings.
		System.out.println("Retrieving the Orb, you decide on you final course of action to escape this cursed place.");
		System.out.println("1. Use your teleportation spell");
		System.out.println("2. Trace your steps back.");
		System.out.println("3. Use the Orbs power.");
		
		String finalResponse = key.next();
		
		if(finalResponse.equals("1")) {
			System.out.println("o	You conjure up your teleportation spell and in a flash you appear in front of your master. You hand him the Orb and he looks at you with a pleased expression on his face. Soon, you become one of the top apprentices and live on to become one of the great wizards of modern times. (TRUE ENDING)");
			System.out.println("\n Congratulations, you got the best possible ending! \nIncase you didn't know, there are 10 endings with 2 secret endings. This is one of them, try and find the other one!");
			System.exit(0);
		} else if (finalResponse.equals("2")) {
			System.out.println("You decide the best way back was to trace your steps and go back where you came from. You leave the castle and venture back through the Woodlands. Realizing you have no real sense of direction you become lost in the woods. Your master never receives the Kyber Orb from you. (ENDING 9/10)");
			System.exit(0);
		} else if (finalResponse.equals("3")) {
			System.out.println("You decide the Orb will be the best way to return back to your master. You stare into the Orb and begin chanting the activation spell you read from a scroll many days ago. The orb’s glow becomes increasingly brighter, and you feel a sudden surge of energy. You have never felt such power. Your eyes glow dark blue, and your mind becomes hazy. The orb overwhelms your weak apprentice mind with so much energy that you simply cannot handle it. You explode into a massive wave of energy. (ENDING 10/10)");
			System.exit(0);
		}
		
		
		//System.out.println("");
	
		

	}

}
