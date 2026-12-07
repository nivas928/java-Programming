package p8;
import java .util.Scanner;
public class Armstrong {
	Scanner sc=new Scanner(System.in);
	int n;
	public void input()
	{
		System.out.println("enter the number: ");
		n=sc.nextInt();
	}
	public void show()
	{
		int temp,rem,sum=0;
		temp=n;
		while(n>0)
		{
			rem=n%10;
			sum=sum+rem*rem*rem;
			n=n/10;
		}
		if(temp==sum)
		{
			System.out.println("armstrong");
		}
		else
		{
			System.out.println("not armstrong");
		}
	}
	public static void main(String[] args) {
		Armstrong p=new Armstrong();
		p.input();
		p.show();
	
	}
}
