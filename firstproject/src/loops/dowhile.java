package loops;

import java.util.Scanner;

public class dowhile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int a = sc.nextInt();
		do {
			System.out.println(a);
			a++;
		}while(a<6);

	}

}
