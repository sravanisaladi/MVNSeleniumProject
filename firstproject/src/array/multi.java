package array;

public class multi {
	public static void main(String args[])
	{
		int arr[][]= {{2,3},{2,0}};
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr.length;j++)
			{
				System.out.print(arr[i][j]);
			}
			System.out.println();
		}
		       if(arr[0][0]==arr[1][0])
				{
					System.out.println("same");
				}
				else
				{
					System.out.println("not same");
				}
	}
}
