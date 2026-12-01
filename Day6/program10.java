/*Implement a file compression program.
• Read data from a text file.
• Compress the contents using Run Length Encoding (RLE).
• Save the compressed data into another file.
• Display original tile size, compressed file size and compression ratio.*/

import java.io.*;
import java.util.Scanner;
public class program10
{
	public static void main(String args[]) throws IOException{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter string:");
		String str=sc.nextLine();
		FileWriter writer=new FileWriter("string.txt");
		int n=str.length();
		writer.write(str);
		writer.close();
		FileReader reader=new FileReader("string.txt");
		Scanner rs=new Scanner(reader);
		String get="";
		while(rs.hasNextLine())
		{
			get=rs.nextLine();
		}
		rs.close();
		reader.close();
		char ch=get.charAt(0);
		int count=1;
		FileWriter writer2=new FileWriter("rle.txt");
		writer2.write(ch);
		char nt=' ';
		String ntstr="";
		for(int i=1;i<n;i++)
		{
			if(get.charAt(i)==ch)
			{
				count++;
			}
			else
			{
				writer2.write(""+count);
				count=1;
				ch=get.charAt(i);
				writer2.write(ch);
			}
		}
		writer2.write(""+count);
		writer2.close();
		FileReader reader2=new FileReader("rle.txt");
		Scanner rs2=new Scanner(reader2);
		String ans="";
		while(rs2.hasNextLine())
		{
			ans=rs2.nextLine();
		}
		reader2.close();
		rs2.close();
		System.out.println("The compressed string is:\n");
		System.out.println(ans+"\n");
		int n2=ans.length();
		float cratio=((float)n2)/((float)n);
		System.out.println("Original file size: "+n+" characters");
		System.out.println("Compressed file size: "+n2+" characters");
		System.out.println("Compression ratio: "+cratio);
	}
}
