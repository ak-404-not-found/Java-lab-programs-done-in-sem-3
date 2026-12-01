import java.util.Scanner;
public class program1
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter age of citizen: ");
		int n=sc.nextInt();                  
		if(n<18&&n>=0)
		{
			System.out.println("Citizen is a minor and not eligible to vote.");
		}
		else if(n>=18&&n<60)
		{
			System.out.println("Citizen is part of the working class and is eligible to vote.");
		}
		else if(n>=60)
		{
			System.out.println("Citizen is a senior citizen and priority must be given for voting.");
		}
		else
		{
			System.out.println("Age cannot be negative.");
		}
	}
}
