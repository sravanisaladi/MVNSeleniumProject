package sample;

public class case2 extends case1{
	int a=9;
	public void sub(int a,int b)
	{
		System.out.println(a-b);
	}
	public static void main(String[] args) {
		
		case2 c2=new case2();
		System.out.println("Example for multilevel inheritance");
		c2.add(0, 5);
		System.out.println(c2.a);
		c2.sub(6, 6);
	}

}
