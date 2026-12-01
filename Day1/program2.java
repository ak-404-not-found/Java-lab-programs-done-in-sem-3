import java.util.Scanner;
public class program2
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter number:");                           
		int n=sc.nextInt();
		int num,rev=0;
		num=n;
		while(n!=0)
		{
			rev=(rev*10)+(n%10);
			n=n/10;
		}
		if(rev==num)
		{
			System.out.println(num+" is a palindrome.");
		}
		else
		{
			System.out.println(num+" is not a palindrome.");
		}

	}
}
