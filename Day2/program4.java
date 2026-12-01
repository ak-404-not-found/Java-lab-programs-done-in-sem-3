import java.util.Scanner;
public class program4
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter number of books:");
		int n=sc.nextInt();
		int []arr=new int[n];
		int i,j,key,nc,temp,c=0;
		System.out.println("Enter the Book IDs:");
		for(i=0;i<n;i++)
		{
			arr[i]=sc.nextInt();
		}
		nc=0;
		do
		{
			System.out.print("\nEnter Book ID to search:");
			key=sc.nextInt();
			for(i=0;i<n;i++)
			{
				if(arr[i]==key)
				{
					i=i+1;
					System.out.println("Book ID found at position "+i+"\n");
					c=1;
					break;
				}
			}
			if(c==0)
			{
				System.out.println("Book ID not found.\n");
			}
			System.out.println("\nEnter 1 to stop searching. Enter any other number to continue searching.");
			nc=sc.nextInt();
		}while(nc!=1);
		for(i=0;i<n;i++)
		{
			for(j=0;j<n-1;j++)
			{
				if(arr[j]>arr[j+1])
				{
					temp=arr[j+1];
					arr[j+1]=arr[j];
					arr[j]=temp;
				}
			}
		}
		System.out.println("Sorted array is:\n");
		for(i=0;i<n;i++)
		{
			System.out.print(arr[i]+"\t");
		}
		int l,h;
		l=arr[0];
		h=arr[n-1];
		nc=0;
		System.out.println("\nThe numbers missing from the range of IDs are:");
		for(i=l+1;i<h;i++)
		{
			c=0;
			for(j=0;j<n;j++)
			{
				if(i==arr[j])
				{
					c=1;
					break;
				}
			}
			if(c==0)
			{
				nc=1;
				System.out.print(i+"\t");
			}
		}
		if(nc==0)
		{
			System.out.println("All the Book IDs are present in this range of IDs.");
		}
		System.out.println("\nTotal number of books in library is: "+n);
	}
}
