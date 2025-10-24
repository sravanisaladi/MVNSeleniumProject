package polymorphism;

public class overriding1 extends overriding{
	@Override
	void G()
	{
		System.out.println("THis is 5G");
		System.out.println("Bandwidth is greater than 1gbps");
	}

	public static void main(String[] args) {
		overriding1 ov1=new overriding1();
		ov1.G();

	}

}
