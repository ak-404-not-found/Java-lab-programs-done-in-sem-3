import java.util.Scanner;

class Vehicle
{
	int mileage;
	String brand;
	Vehicle(int m, String b)
	{
		this.mileage=m;
		this.brand=b;
	}
	void printdetails()
	{
		System.out.println("\nMileage: "+mileage+" km/hr");
		System.out.println("Brand: "+brand);
	}
}

class Bike extends Vehicle
{
	String chaintype;
	int power;
	Bike(int m,String b,String ctype,int p)
	{
		super(m,b);
		this.chaintype=ctype;
		this.power=p;
	}
	void printdetails()
	{
		super.printdetails();
		System.out.println("Chain type of bike: "+chaintype);
		System.out.println("CC of bike: "+power+"\n");
	}
}

class Car extends Vehicle
{
	int doorno,airbagno;
	Car(int m,String b,int dno,int ano)
	{
		super(m,b);
		this.doorno=dno;
		this.airbagno=ano;
	}
	void printdetails()
	{
		super.printdetails();
		System.out.println("Number of doors of car: "+doorno);
		System.out.println("Number of airbags in car: "+airbagno+"\n");
	}
}

class program7
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		int m,p,dno,ano;
		String b,ctype;
		System.out.println("Enter mileage of bike:");
		m=sc.nextInt();
		System.out.println("Enter brand of bike:");
		sc.nextLine();
		b=sc.nextLine();
		System.out.println("Enter chain type of bike:");
		ctype=sc.nextLine();
		
		System.out.println("Enter power (in cc) of bike:");
		p=sc.nextInt();
		Bike b1=new Bike(m,b,ctype,p);
		b1.printdetails();
		
		System.out.println("Enter mileage of car:");
		m=sc.nextInt();
		System.out.println("Enter brand of car:");
		sc.nextLine();
		b=sc.nextLine();
		System.out.println("Enter number of doors of car:");
		dno=sc.nextInt();
		System.out.println("Enter number of airbags of car:");
		ano=sc.nextInt();
		Car c1=new Car(m,b,dno,ano);
		c1.printdetails();
	}
}
