import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class set {
	public static void main(String args[])
	{
		Set<Integer>set=new HashSet<Integer>();
		set.add(10);
		set.add(1);
		set.add(110);
		set.add(40);
		set.add(10);
		set.add(60);
		System.out.println(set);
		for(int i:set)
		{
			System.out.println(i);
		}
		System.out.println("using iterator: ");
		Iterator<Integer>itr=set.iterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		
		
	}

}
