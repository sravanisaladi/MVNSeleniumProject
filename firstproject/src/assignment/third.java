package assignment;

import java.util.Scanner;

public class third {
	public static void main(String args[])
	{
		System.out.println("Enter a string with 0s and 1s:  ");
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		System.out.println("The string is:  " +s);
		char s1[]=s.toCharArray();
		for(int i=0;i<s1.length;i++)
		{
			if(s1[i]=='0' || s1[i]=='1')
			{
				s1[i]='2';
			}
		}
		System.out.println("The string replaced by 2 is:");
		System.out.println(s1);
		
	}

}
