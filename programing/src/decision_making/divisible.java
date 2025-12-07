package decision_making;

import java.util.Scanner;

public class divisible {
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a NO:");
		int n =sc.nextInt();
         div(n);		
	}
	public static void div(int a)
	{
		if((a%5==0) && (a%11==0))
		{
			System.out.println("yes "+ a+" are divisible by 5 and 11 ");
		}
		else
		{
			System.out.println(a+"not divisible by 5 and 11");
		}
	}

}
 