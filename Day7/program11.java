import java.util.*;
import java.io.*;

abstract class Tickno
{
	public static int ticketno=0;
}
class SeatUnavailable extends Exception
{
	public SeatUnavailable(String message)
	{
		super(message);
	}
}

class InvalidSeatNo extends Exception
{
	public InvalidSeatNo(String message)
	{
		super(message);
	}
}
class NameNotThere extends Exception
{
	public NameNotThere(String message)
	{
		super(message);
	}
}



class ticket extends Tickno
{
	void initialize()
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the total number of seats available:");
		ticketno=sc.nextInt();
	}
	
	
	void book() throws SeatUnavailable, InvalidSeatNo
	{
		int bookno;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of tickets to book:");
		bookno=sc.nextInt();
		if(ticketno==0)
		{
			throw new SeatUnavailable("There are no seats left.\n");
		}
		else if(bookno>ticketno)
		{
			throw new InvalidSeatNo("Cannot book more than available seats.\n");
		}
		System.out.println("Enter name of person booking:");
		String name;
		sc.nextLine();
		name=sc.nextLine();
		System.out.println("Booking complete!\n");
		String n="\nName of Person booking: "+name;
		String seat="\nNumber of seats booked: "+bookno;
		String display=n+seat;
		try
		{
			FileReader reader=new FileReader("reservation.txt");
			Scanner rs=new Scanner(reader);
			String total="";
			while(rs.hasNextLine())
			{
				total=total+"\n"+rs.nextLine();
			}
			total=total+display;
			FileWriter writer=new FileWriter("reservation.txt");
			writer.write(total);
			reader.close();
			rs.close();
			writer.close();
		}
		catch(IOException e)
		{
			System.out.println("File exception encountered: "+e+"\n");
		}
		finally
		{
			ticketno=ticketno-bookno;
			checkseat();
		}
	}


	void cancel() throws NameNotThere
	{
		String checkn;
		int bno=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter name which booked tickets to cancel:");
		checkn=sc.nextLine();
		try
		{
			FileReader reader=new FileReader("reservation.txt");
			Scanner rs=new Scanner(reader);
			String line;
			String total="";
			int f=0;
			while(rs.hasNextLine())
			{
				line=rs.nextLine();
				if(line.contains(checkn)==false)
				{
					total=total+"\n"+line;
				}
				else
				{
					f=1;
					if(rs.hasNextLine())
					{
						line=rs.nextLine();
						char c;
						int lno=line.length();
						for(int i=0;i<lno;i++)
						{
							c=line.charAt(i);
							if(Character.isDigit(c))
							{
								bno=bno*10+Character.getNumericValue(c);
							}
						}
					}
				}
			}
			if(f==0)
			{
				throw new NameNotThere("There is no ticket reservation under "+checkn+"\n");
			}
			FileWriter writer=new FileWriter("reservation.txt");
			writer.write(total);
			System.out.println("Ticket cancellation successful!\n");
			reader.close();
			rs.close();
			writer.close();
		}
		catch(IOException e)
		{
			System.out.println("File exception encountered: "+e+"\n");
		}
		finally
		{
			ticketno=ticketno+bno;
			checkseat();
		}
	}
	
	
	void checkseat()
	{
		System.out.println("Number of seats available: "+ticketno+"\n");
	}
	
	
	void viewres()
	{
		String total="";
		try
		{
			FileReader reader=new FileReader("reservation.txt");
			Scanner rs=new Scanner(reader);
			while(rs.hasNextLine())
			{
				total=total+"\n"+rs.nextLine();
			}
			System.out.println("The reservation details are:\n\n");
			if(total=="")
			{
				System.out.println("No tickets reserved.\n");
			}
			System.out.println(total);
			reader.close();
			rs.close();
		}
		catch(IOException e)
		{
			System.out.println("File exception encountered: "+e+"\n");
		}
		finally
		{
			checkseat();
		}
	}
}
	
 
public class program11
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		ticket t=new ticket();
		t.initialize();
		int choice=1;
		try
		{
			FileWriter writer=new FileWriter("reservation.txt");
			writer.close();
		}
		catch(IOException e)
		{
			System.out.println("File exception encountered: "+e+"\n");
		}
		while(choice!=0)
		{
			System.out.println("Enter 1 to book ticket.");
			System.out.println("Enter 2 to cancel ticket.");
			System.out.println("Enter 3 to check seat availability.");
			System.out.println("Enter 4 to view reservation details.");
			System.out.println("Enter 0 to exit.\n");
			System.out.print("Enter choice:");
			choice=sc.nextInt();
			if(choice==1)
			{
				try
				{
					t.book();
				}
				catch(SeatUnavailable e)
				{
					System.out.println("Caught exception: "+e.getMessage()+"\n");
				}
				catch(InvalidSeatNo e)
				{
					System.out.println("Caught exception: "+e.getMessage()+"\n");
				}
			}
			else if(choice==2)
			{
				try
				{
					t.cancel();
				}
				catch(NameNotThere e)
				{
					System.out.println("Caught exception: "+e.getMessage()+"\n");
				}
			}
			else if(choice==3)
			{
				t.checkseat();
			}
			else if(choice==4)
			{
				t.viewres();
			}
			else if(choice==0)
			{
				System.out.println("Exiting...\n");
			}
			else
			{
				System.out.println("Please enter valid choice.\n");
			}
		}
	}
}
