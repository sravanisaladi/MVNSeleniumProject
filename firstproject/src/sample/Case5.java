package sample;

public class Case5 extends Case4{
	public void A()
	{
		System.out.println("Example for abstraction");
	}
	public void B()
	{
		System.out.println(6);
	}
	public void C()
	{
		System.out.println('a');
	}
	
	public static void main(String[] args) {
		Case5 c5=new Case5();
		c5.A();
		c5.B();
		c5.C();
		

	}

}
