package com.array.problems;

public class LargeNo {
	
	public static void main(String[] args) {
//		int[] a= {2,4,7,1};
		int a[]=new int[6];
		a[0]=3;
		a[1]=9;
		a[2]=1;
		a[4]=10;
		a[2]=6;
		int max=a[0];
		
			for(int i=1;i<=a.length;i++) {
				if(a[i]>max) {
					max=a[i];
					
					System.out.println("The largest number:"+max);
					
				}
				
			
			}
		
	}

}
