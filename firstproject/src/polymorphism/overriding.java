package polymorphism;

public class overriding {
	void G()
	{
		System.out.println("This is 4G");
		System.out.println("Bandwidth is 200mbps");
	}
	public static void main(String args[])
	{
		overriding ov=new overriding();
		ov.G();
	}

}
