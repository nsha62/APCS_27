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
		String input = sc.nextLine();
		
		int x = 0;
		while(x<input.length()) {
			System.out.println(input.substring(x,x+1));
			x=x+1;
		}
		


		
	}
}
