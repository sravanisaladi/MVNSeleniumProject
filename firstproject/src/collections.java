import java.util.ArrayList;
import java.util.List;

public class collections {
	public static void main(String args[])
	{
		List<Integer> li=new ArrayList<Integer>();
		li.add(10);
		li.add(20);
		li.add(30);
		li.add(60);
		li.add(10);
		li.remove(1);
		System.out.println(li);
		for(int i:li) {
			System.out.println(i);
			
		}

		System.out.println("The value at 1 position is:" +li.get(1));
	}

}
