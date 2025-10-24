package GroupB;

import java.util.Scanner;

public class second {

	public static void main(String[] args) {
		int count;
		System.out.println("Enter the string: ");
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		char arr[]=s.toCharArray();
		System.out.println("The duplicate characters are:");
		for(int i=0;i<arr.length;i++)
		{
			count=1;
			for(int j=1;j<arr.length;j++)
			{
				if(arr[i] ==arr [j] && arr[j] !=' ');
				{
					count++;
					arr[j]='0';
					
				}
			
			if(count > 1 && arr[i] !=' ')
			{
				System.out.println(arr[i]);
			}
	}
		}}

}
