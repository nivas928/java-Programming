package p8;
import java.util.Scanner;
public class Fabonicc {
	Scanner sc=new Scanner(System.in);
	int a=0,b=1,c;
	int n;
	public void input()
	{
		System.out.println("enter no of term: ");
		n=sc.nextInt();
		
	}
	public void display()
	{
		int i;
		for(i=1;i<=n;i++)
		{
			System.out.println(a);
			c=a+b;
			a=b;
			b=c;
		}
	}

	public static void main(String[] args) {
		Fabonicc f=new Fabonicc();
		f.input();
		f.display();

	}

}
