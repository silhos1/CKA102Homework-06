package hw8;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Ans1 {

	@SuppressWarnings("deprecation")
	//
	public static void main(String[] args) {

		List<Object> list1 = new ArrayList<>();
		list1.add(new Integer(100));
		list1.add(new Double(3.14));
		list1.add(new Long(21L));
		list1.add(new Short("100"));
		list1.add(new Double(5.1));
		list1.add("Kitty");
		list1.add(new Integer(100));
		list1.add(new Object());
		list1.add("Snoopy");
		list1.add(new BigInteger("1000"));

		//
		Iterator<Object> itr = list1.iterator();
		while (itr.hasNext())
			System.out.print(itr.next() + " ");
		System.out.println();

		//
		for (int i = 0; i < list1.size(); i++)
			System.out.print(list1.get(i) + " ");
		System.out.println();

		//
		for (Object obj : list1)
			System.out.print(obj + " ");
		System.out.println();

//	===========================================================

		
		Iterator<Object> itr2 = list1.iterator();
		while (itr2.hasNext()) {
			if (!(itr2.next() instanceof java.lang.Number)) {
				itr2.remove();
			}
		}

		
		for (Object obj : list1)
			System.out.print(obj + " ");
		System.out.println();

	}

}
