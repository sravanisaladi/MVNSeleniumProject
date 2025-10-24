package GroupB;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class unique {

	public static void main(String[] args) {
		List<Integer> li=new ArrayList<Integer>();
		li.add(4);
		li.add(3);
		li.add(7);
		li.add(2);
		li.add(5);
		Collections.sort(li);
		System.out.println(li.get(4));
		li.remove(4);
		Set<Integer>set=new TreeSet<Integer>();
		set.addAll(li);
		System.out.println(set);
		Integer first=set.stream().findFirst().get();
		set.remove(first);
		System.out.println(set);
		for(int i: set)
		{
			System.out.println("available numbers are: " +i);
		}
		

	}

}
