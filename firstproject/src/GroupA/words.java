package GroupA;

import java.util.Scanner;

public class words {
	public static void main(String args[])
	{
		int count=0;
		String s="I am sravani";
		String arr[]=s.split(" ");
		System.out.println("using split:" +arr.length);
		char s1[]=s.toCharArray();
		for(int i=0;i<s1.length;i++)
		{
			if(s1[i]==' ')
			{
				count++;
			}
		}
		System.out.println(count+1);
		
	}
}
