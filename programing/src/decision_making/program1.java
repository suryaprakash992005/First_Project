package decision_making;
import java.util.Scanner;

public class program1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("...........");
		int a=sc.nextInt();
		int b=sc.nextInt();
		int x=max(a,b);
		System.out.println(x+"is maximun");

	}
	public static int max(int c,int d)
	{
		if(c>d)
		{
           return c;		
            }
		else {
                  return d;		
                  }
		
	}

}
