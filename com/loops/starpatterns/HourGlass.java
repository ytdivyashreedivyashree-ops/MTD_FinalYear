package com.loops.starpatterns;

public class HourGlass {

	public static void main(String[] args) {
		int n = 5;
		int star = n + 2, space = -1;
		for (int rows = 1; rows <= n; rows++) {
			if (rows <= 3) {
				space++;
				star -= 2;
			} else {
				space--;
				star += 2;
			}
			for (int i = 1; i <= space; i++) {
				System.out.print(" ");
			}

			for (int i = 1; i <= star; i++) {
				System.out.print("*");
			}
			System.out.println();
		}

	}

}
