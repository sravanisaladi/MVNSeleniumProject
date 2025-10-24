package assignment;

import java.util.Scanner;

public class String_space {

	public static void main(String[] args) {
		char temp;
		System.out.println("Enter string:");
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		System.out.println("The string is:  " +s);
		char s1[]= s.toCharArray();
		for(int i=0;i<s.length();i++)
		{
			if(s1[i]==' ')
			{
				temp=s1[i];
				s1[i]=s1[i+1];
				
			}
		}
		System.out.println("String without white spaces is: ");
		System.out.println(s1);
	}

}
