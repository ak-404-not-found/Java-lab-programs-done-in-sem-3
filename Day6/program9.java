/*9. Write a Java program to read integers from a file identify Armstrong numbers
among them, copy them into another file and display the total count.*/
import java.io.*;
import java.util.Scanner;
public class program9{
    public static void main(String[] args) throws IOException{
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number of elements:");
        int n=sc.nextInt();
        int no,i;
        FileWriter writer=new FileWriter("numbers.txt");
        for(i=0;i<n;i++)
        {
            no=sc.nextInt();
            writer.write(no+"\n");
        }
        writer.close();
        FileReader reader=new FileReader("numbers.txt");
        Scanner rs=new Scanner(reader);
        int []arr=new int[n];
        int c=0;
        while(rs.hasNextInt())
        {
            int number=rs.nextInt();
            arr[c]=number;
            c++;
        }
        rs.close();
        reader.close();
        FileWriter writer2=new FileWriter("armstrong.txt");
        for(i=0;i<c;i++)
        {
            int newn=arr[i];
            int num=newn;
            int sum=0;
            int t=0;
            while(newn!=0)
            {
            	t=newn%10;
                sum=sum+(t*t*t);
                newn=newn/10;
            }
            if(sum==num)
            {
                writer2.write(num+"\n");
            }
        }
        writer2.close();
        System.out.println("The armstrong numbers are:");
        FileReader reader2=new FileReader("armstrong.txt");
        Scanner rs2=new Scanner(reader2);
        int count=0;
        while(rs2.hasNextInt())
        {
            int z=rs2.nextInt();
            System.out.print(z+"  ");
            count++;
        }
        System.out.println("\n");
        System.out.println("Total count of armstrong numbers: "+count);
        reader2.close();
        rs2.close();
    }
}
