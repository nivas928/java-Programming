package p8;
import java.util.Scanner;
public class Factorial {
	int n;
	Scanner sc=new Scanner(System.in);
	public void input()
	{
		System.out.println("enter the number: ");
		n=sc.nextInt();
	}
	public void display()
	{
		int i;
		long fact=1;
		for(i=1;i<=n;i++)
		{
			fact=fact*i;
		}
		System.out.println(fact);
	}

	public static void main(String[] args) {
		Factorial f=new Factorial();
		f.input();
		f.display();

	}

}
