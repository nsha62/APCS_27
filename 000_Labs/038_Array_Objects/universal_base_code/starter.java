/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		Warrior[] war = new Warrior[100];
		for(int x = 0; x < war.length; x++){
			war[x] = new Warrior();
		}

		Wizard[] wiz = new Wizard[100];
		for(int x = 0; x < wiz.length; x++){
			wiz[x] = new Wizard();
		}

		
		int a = 99;
		int b = 99;
		while(a >= 0 && b >= 0){
			war[a].attack(wiz[b]);
			System.out.println();
			if(wiz[b].getHealth() <= 0){
				b = b-1;
			}
			else{
				wiz[b].attack(war[a]);
				System.out.println();
				if(war[a].getHealth() <= 0){
					a = a-1;
				}
			}
		}
		if(a >= 0){
			System.out.println("Warriors win with " + (a+1) + " warriors left!");
		}
		else{
			System.out.println("Wizards win with " + (b+1) + " wizards left!");
		}

	}
}
