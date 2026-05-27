package np;

import java.util.Scanner;

public class ConditionalStatement {

	public static void main(String[] args) {
		
		int age = 17;
		
		if(age >= 18) {
			System.out.println("You are eligible to vote.");
		}
		
		int grade = 39;
		
		if(grade >=80) {
			System.out.println("You are distionction.");
		}else if(grade >=40) {
			System.out.println("You passed.");
		}else {
			System.out.println("sorry you fail");
		}
		
		
		// switch condition
		Scanner sc = new Scanner(System.in);
		
		int choice = sc.nextInt();
		
		switch(choice) {
		case 1:
		case 2:
		case 3:
			System.out.println("Start Game."); break;
		case 4: 
			System.out.println("Setting."); break;
		default:
			System.out.println("exit game");
		}
		
		
		
		

	}

}
