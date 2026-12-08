/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Input a full name (first and last): ");
		String name = sc.nextLine();
		System.out.println();

		//find space
		String cha = "";
		int space = 0;
		for(int x=0; x<name.length(); x++) {
			cha = name.substring(x, x+1);
			if (cha.equals(" ")) {
				space = name.indexOf(cha);
			}
		}
		
		//find length
		String lastName = name.substring(space+1);
		System.out.print("The last name is: ");
		System.out.print(lastName);



		
	}
}
