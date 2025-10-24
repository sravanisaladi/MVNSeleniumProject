package sample;

public class case3 extends case2 {
	public void mul(int a, int b)
	{
		System.out.println(a*b);
	}
	public static void main(String[] args) {
		case3 c3=new case3();
		System.out.println("Second example for multilevel inheritance");
		c3.mul(7, 9);
		c3.add(4,3);
		c3.sub(0, 8);
		
		

	}

}
