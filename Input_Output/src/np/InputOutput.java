package np;

import java.util.Scanner;

public class InputOutput {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Your Name : "+ sc.nextLine());
		System.out.print("Enter Your Age : "+ sc.nextInt());
		System.out.print("Enter Your High : "+ sc.nextDouble());
		System.out.print("Enter Your Grade (eg: A,B); " + sc.next());
		System.out.printf("Format : My Name is %s and My Age is %d ","Nay Phyo",23);
		//printf
		
	}

}
