import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class hashmap {

	public static void main(String[] args) {
		Map<Integer,String>hmap=new HashMap<Integer,String>();
		hmap.put(1,"a");
		hmap.put(2, "b");
		hmap.put(3, "c");
		hmap.put(1, "v");
	
		System.out.println(hmap);
		System.out.println(hmap.get(1));
		Set<Integer>set=new HashSet<Integer>();
		System.out.println(set);
		for(int key:set)
		{
			System.out.println(hmap.get("a"));
		}
		
		
		

	}

}
