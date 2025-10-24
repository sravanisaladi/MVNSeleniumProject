
public class interfac2 implements interfac1{
	public void A()
	{
		System.out.println("it is a");
	}
	public void B()
	{
		System.out.println("it is b");
	}
	public static void main(String args[])
	{
		interfac2 inf=new interfac2();
		inf.A();
		inf.B();
	}

}
