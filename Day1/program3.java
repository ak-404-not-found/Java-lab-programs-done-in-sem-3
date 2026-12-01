import java.util.Scanner;
public class program3
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		int n=0;
		do
		{
			System.out.println("Enter 1 to find square of number.");
			System.out.println("Enter 2 to find cube of number.");
			System.out.println("Enter 3 to check if number is odd or even.");
			System.out.println("Enter 4 to quit.");
			System.out.print("Enter choice:");
			n=sc.nextInt();
			if(n==1)
			{
				System.out.print("Enter number:");
				int num=sc.nextInt();
				int sq=num*num;
				System.out.println("\nSquare of "+num+" is "+sq+"\n");
			}
			else if(n==2)
			{
				System.out.print("Enter number:");
				int num=sc.nextInt();
				int cube=num*num*num;
				System.out.println("\nCube of "+num+" is "+cube+"\n");
			}
			else if(n==3)
			{
				System.out.print("Enter number:");
				int num=sc.nextInt();
				if(num%2==0)
				{
					System.out.println("\n"+num+" is an even number."+"\n");
				}
				else
				{
					System.out.println("\n"+num+" is an odd number."+"\n");
				}

			}

			{
				System.out.println("\nExiting...");
			}
			else
			{
				System.out.println("Please enter valid choice.");
			}
		}while(n!=4);
	}
}
