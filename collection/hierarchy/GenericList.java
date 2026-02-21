package collection.hierarchy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class GenericList {

	public static void main(String[] args) {

		List<String> nameList=new ArrayList<>();
		nameList.add("Ravi");
		nameList.add("Shashank");
		nameList.add("kiran");
		//nameList.addFirst(3);             //cannot take other values than a string
		System.out.println(nameList);
		System.out.println("===========================================");
		
		List<Integer> nums=new LinkedList<Integer>();
		nums.add(1);
		nums.add(2);
		nums.add(6);
		nums.add(3);
		//nums.add("Kiran");               //Doesn't take values other than integer
		System.out.println(nums);
		
		
		System.out.println("===========================================");
		Collections.sort(nameList);
		System.out.println(nameList);
		System.out.println("===========================================");
		Collections.sort(nums);
		System.out.println(nums);
		
		Collections.reverse(nameList);
		System.out.println(nameList);
		
		
	}

}
