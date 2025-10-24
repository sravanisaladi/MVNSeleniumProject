package constructors;

public class case_parametarized {
	case_parametarized(int a, int b)
	{	
		System.out.println("example for parametarized constructors");
		System.out.println(a+b);
	}
	public static void main(String args[])
	{
		case_parametarized cp=new case_parametarized(5,6);
	
	}

}
