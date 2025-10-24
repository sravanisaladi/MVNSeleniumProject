package assignment;

import java.util.Arrays;
import java.util.Scanner;

public class array1 {
	public static void main(String args[])
	{	
		int arr[]=new int[10];
		int temp=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of the array:");
		int n=sc.nextInt();
		for(int i=0;i<n;i++)
		{
			arr[i]=sc.nextInt();
		}
		System.out.println("The elements entered in the array are:");
		for(int i=0;i<n;i++)
		{
			System.out.print(arr[i]);
			System.out.print('\t');
		}
		System.out.println();
		System.out.println("The second largest number in array is");
		for(int i=0;i<n;i++)
		{
			for(int j=i+1;j<n;j++)
			{
				if(arr[i]>arr[j])
				{
					temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
		}
		System.out.println(arr[n-2]);
		
	}
}
