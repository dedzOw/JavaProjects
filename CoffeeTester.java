//Jonny Shank

import java.util.Scanner;
public class CoffeeTester {

	public static void main(String[] args) {
		Scanner key = new Scanner(System.in);
		
		System.out.println("Welcome to Coffee Hour!!!");
		
		//Creates two objects of the type coffee
		Coffee coffee1 = new Coffee();
        Coffee coffee2 = new Coffee();
        
        //First Coffee
        System.out.println("What's the name of the first coffee?");
        String name1 = key.nextLine();
        coffee1.setName(name1);

        System.out.println("What's the caffeine content?");
        int caffeine1 = key.nextInt();
        coffee1.setCaffeine(caffeine1);
        key.nextLine();
        
        //Second Coffee
        System.out.println("What's the name of the second coffee?");
        String name2 = key.nextLine();
        coffee2.setName(name2);

        System.out.println("What's the caffeine content?");
        int caffeine2 = key.nextInt();
        coffee2.setCaffeine(caffeine2);
        
        //Assigns risky variable and prints 
        
        double risky1 = coffee1.RiskyAmount();
        double risky2 = coffee2.RiskyAmount();
        
        System.out.println("It would take "+ risky1 +" cups of " +coffee1.getName()+" before it’s dangerous to drink\r\n"
        		+ "more.");
        System.out.println("It would take "+ risky2 +" cups of " +coffee2.getName()+" before it’s dangerous to drink\r\n"
        		+ "more.");
        
        
        
        
        
        
        
        
	}

}
