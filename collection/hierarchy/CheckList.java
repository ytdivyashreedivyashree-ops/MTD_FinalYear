package collection.hierarchy;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class CheckList {

	public static void main(String[] args) {

		List list1 = new ArrayList();
		list1.add(1);
		list1.add(false);
		list1.add("Ravi");
		list1.add('c');
		list1.add(2.5);
		list1.add(null);
		list1.add(188298298);

		System.out.println(list1);
		System.out.println("=============================================");

		List list2 = new LinkedList();
		list2.add("adji");
		list2.add(2);
		list2.add(true);
		list2.add(2.4);

		System.out.println(list2);

		System.out.println("=============================================");

		Object[] o = { 1, 2.3, 'c', "hii", false };

		System.out.println(o[0]);
		System.out.println(o[1]);
		System.out.println(o[2]);
		System.out.println(o[3]);
		System.out.println(o[4]);
	}

}
