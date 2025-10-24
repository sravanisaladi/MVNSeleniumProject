package GroupA;

public class reverse {

	public static void main(String[] args) {
		String s="HELLO";
		String rev="";
		char s1[]=s.toCharArray();
		for(int i=s1.length-1;i>=0;i--)
		{
			rev+=s1[i];
		}
		System.out.println("using normal char array:" +rev);
	}

}
