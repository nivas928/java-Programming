package p8;

import java.util.Scanner;

public class Reverse {
	Scanner sc=new Scanner(System.in);
	int n;
	public void input()
	{
		System.out.println("enter the number:");
		n=sc.nextInt();
		
	}
	public void show()
	{
		int temp,rev=0,rem;
		temp=n;
		while(n>0)
		{
			rem=n%10;
			rev=rev*10+rem;
			n=n/10;
		}
		System.out.println(rev);
		
	}
	public static void main(String[] args) {
		Reverse p=new Reverse();
		p.input();
		p.show();

}

}
