package sample;

public class Case7 implements Case6{
	public void A()
	{
		System.out.println("Example for inheritence");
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
		Case6 c7=new Case7();
		c7.A();
		c7.B();
		c7.C();

	}

}
