package GroupA;

import java.util.ArrayList;
import java.util.List;

public class arraycompare {
	public static void main(String args[])
	{
		String arr[]= {"apple","bat","cat","dog"};
		int count=0;
		List<String> li=new ArrayList<String>();
		li.add("apple");
		li.add("bat");
		li.add("cow");
		li.add("dog");
		if(arr.length==li.size())
		{
			System.out.println("both are having same size");
			
		}
		else
		{
			System.out.println("both are  not having same size");
		}
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i].equals(li.get(i)))
			{
				count++;
				System.out.println("same strings are:" +arr[i]);
			}
		}
		System.out.println("The count that has same strings are:" +count);
	}

}
