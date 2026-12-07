package p8;
import java.util.Scanner;
public class Palindrome {
	
		Scanner sc=new Scanner(System.in);
		int n;
		public void input()
		{
			System.out.println("enter the number: ");
			n=sc.nextInt();
		}
		public void display()
		{
			int temp,rem,rev=0;
			temp=n;
			while(n>0)
			{
				rem=n%10;
				rev=rev*10+rem;
				n=n/10;
			}
			if(temp==rev)
			{
				System.out.println("palindrome");
			}
			else
			{
				System.out.println("not palindrome");
			}
		}
			
		
	public static void main(String[] args) {
		Palindrome p=new Palindrome();
		p.input();
		p.display();

	}

}
