import java.util.Scanner;
public class program5
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter row and column of 1st matrix:");
		int r1=sc.nextInt();
		int c1=sc.nextInt();
		System.out.println("Enter row and column of 2nd matrix:");
		int r2=sc.nextInt();
		int c2=sc.nextInt();
		int [][]m1=new int[r1][c1];
		int [][]m2=new int[r2][c2];
		System.out.println("Enter elements of 1st matrix:");
		int i,j,k;
		for(i=0;i<r1;i++)
		{
			for(j=0;j<c1;j++)
			{
				m1[i][j]=sc.nextInt();
			}
		}
		System.out.println("Enter elements of 2nd matrix:");
		for(i=0;i<r2;i++)
		{
			for(j=0;j<c2;j++)
			{
				m2[i][j]=sc.nextInt();
			}
		}
		System.out.println("The 1st matrix is:");
		for(i=0;i<r1;i++)
		{
			for(j=0;j<c1;j++)
			{
				System.out.print(m1[i][j]+"\t");
			}
			System.out.print("\n");
		}
		System.out.println("The 2nd matrix is:");
		for(i=0;i<r2;i++)
		{
			for(j=0;j<c2;j++)
			{
				System.out.print(m2[i][j]+"\t");
			}
			System.out.print("\n");
		}
		if(r1==r2&&c1==c2)
		{
			int [][]d=new int[r1][c1];
			for(i=0;i<r1;i++)
			{
				for(j=0;j<r1;j++)
				{
					d[i][j]=m1[i][j]-m2[i][j];
				}
			}
			System.out.println("The difference of m1 and m2 is:");
			for(i=0;i<r1;i++)
			{
				for(j=0;j<r1;j++)
				{
					System.out.print(d[i][j]+"\t");
				}
				System.out.print("\n");
			}
		}
		else
		{
			System.out.println("Subtraction between matrices is not possible as number of rows and columns are not same.");
		}
		if(c1==r2)
		{
			int [][]multi=new int[r1][c2];
			for(i=0;i<r1;i++)
			{
				for(j=0;j<c2;j++)
				{
					multi[i][j]=0;
				}
			}
			for(i=0;i<r1;i++)
			{
				for(j=0;j<c2;j++)
				{
					for(k=0;k<r2;k++)
					{
						multi[i][j]=multi[i][j]+(m1[i][k]*m2[k][j]);
					}
				}
			}
			System.out.println("The product of matrices is:");
			for(i=0;i<r1;i++)
			{
				for(j=0;j<c2;j++)
				{
					System.out.print(multi[i][j]+"\t");
				}
				System.out.print("\n");
			}
			int [][]t=new int[c2][r1];
			for(i=0;i<r1;i++)
			{
				for(j=0;j<c2;j++)
				{
					t[j][i]=multi[i][j];
				}
			}
			System.out.println("The transpose of the product matrix is:");
			for(i=0;i<c2;i++)
			{
				for(j=0;j<r1;j++)
				{
					System.out.print(t[i][j]+"\t");
				}
				System.out.print("\n");
			}
			int a,x;
			System.out.println("The sum of each row of product matrix is:");
			for(i=0;i<r1;i++)
			{
				a=0;
				for(j=0;j<c2;j++)
				{
					a=a+multi[i][j];
				}
				x=i+1;
				System.out.println(a+" is the sum of elements in row "+x);
			}
		}
		else
		{
			System.out.println("Multiplication of matrices is not possible as c1 is not equal to r2.");
		}
	}
}
