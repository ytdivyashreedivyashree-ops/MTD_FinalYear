package com.loops.starpatterns;

public class Arrows {

	@SuppressWarnings("unused")
	public static void main(String[] args) {
		
		int n=5,star=0,space=3;
		
			
			for(int row=1;row<=n;row++)
			{
				if(row<=3) {
					star++;
					space--;
				}
				else {
					star--;
					space++;
				}
//			for (int s = 1; s <= space; s++) {
//	                System.out.print(" ");
//	            }
			for(int i=1;i<=star;i++)
				System.out.print("*");
			System.out.println();
			}
		}

	}


