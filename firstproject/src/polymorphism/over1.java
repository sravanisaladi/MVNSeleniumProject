package polymorphism;

public class over1 extends over{
	@Override
	public void G()
	{
		System.out.println("This is 5G");
		System.out.println("Bandwidth is 200mbps");
	}
	public static void main(String args[])
	{
		over1 ov=new over1();
		ov.G();
	}

}
