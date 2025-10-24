package assignment;

import java.util.Scanner;

public class third1 {

	public static void main(String args[])
	{ 
		String s1="";
		System.out.println("Enter a string with 0s and 1s:  ");
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		for(int i=0;i<s.length();i++)
		{
			if(s.charAt(i)=='0' || s.charAt(i)=='1')
			{
				s1=s1+2;
			}
			else
			{
				s1=s1+s.charAt(i);
			}
		}
		System.out.println("The string replaced by 2 is:"+s1);
		
	}
}
