package sample;

public class case12 extends case1 {
	public void n()
	{
		System.out.println("for Hierarchial inheritance");
	}

	public static void main(String[] args) {
		case12 c12=new case12();
		c12.n();
		c12.add(1, 0);
	}

}
