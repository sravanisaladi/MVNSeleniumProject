
public class abstractex1  extends abstractionex{
	public void A()
	{
		System.out.println("it is a");
		
	}
	public void B(int a, int b)
	{
		System.out.println(a+b);
	}
	public static void main(String args[])
	{
		abstractex1 ab=new abstractex1();
		
		ab.B(10, 5);
		ab.A();
	}
}
