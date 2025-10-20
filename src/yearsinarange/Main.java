package yearsinarange;

import java.util.Scanner;

public class Main {
	public static void main(String args[]) {
		boolean on = true; //enables loop
		Scanner input = new Scanner(System.in);
		while (on == true) {
			System.out.println("Enter a year: ");
			String year = input.nextLine();//saves 
			int number = 0;//creates counter of repeating numbers
			for (int a = 0; a < year.length(); a++) {
				for (int b = a + 1; b < year.length(); b++) {
					if (year.charAt(a) == year.charAt(b)){ //if first digit = second digit
						number++;//increment
					}
				}
			}
			System.out.println("Number of repeating digits in " + year + " is " + number);//outputs result
		}
	}
}
