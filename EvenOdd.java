package p8;
import java.util.Scanner;
public class EvenOdd {
	int n;
	Scanner sc=new Scanner(System.in);
	public void input()
	{
		System.out.println("how many no you want to enter: ");
		n=sc.nextInt();
	}
	public void show()
	{
		int i=1,even=0,odd=0;
		int sum=0;
		while(i<=n)
		{
			System.out.println("enter tne no"+i+":");
			int num=sc.nextInt();
			if(num%2==0)
			{
				System.out.println("even");
				even++;
			}
			else
			{
				System.out.println("odd");
				odd++;
			}
			i++;
		}
		System.out.println(even);
		System.out.println(odd);
	}
	public static void main(String[]args)
	{
		EvenOdd d=new EvenOdd();
		d.input();
		d.show();
	}
}
