package GroupB;

import java.util.HashMap;
import java.util.Map;

public class one {
	public static void main(String[] args) {
		String s="I am sravani a good girl";
		String arr[]=s.split(" ");
		Map<Integer,String> map= new HashMap<Integer,String>();
		for(int i=0;i<arr.length;i++)
		{
			map.put(i,arr[i]);
		}
		System.out.println(map.size());
	

	}



}
