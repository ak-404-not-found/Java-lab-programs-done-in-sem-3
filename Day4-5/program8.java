import java.util.Scanner;
//Person class
abstract class Person
{
	int id;
	String name,dept;
	Person(int ID,String n,String d)
	{
		id=ID;
		name=n;
		dept=d;
		String performance="Not yet calculated.";
	}

	//Abstract methods to show overriding
	abstract void calculatePerformance();
	abstract void displayDetails();
}




//Student class
class Student extends Person
{
	String classno;
	int marks;
	int projectno;
	Student(int ID,String n,String d,String c,int m)
	{
		super(ID,n,d);
		classno=c;
		marks=m;
		projectno=0;
	}

	//Implementation of the abstract methods (runtime polymorphism)
	void calculatePerformance()
	{
		if(marks>=90)
		{
			performance="A grade";
		}
		else if(marks>=80)
		{
			performance="B grade";
		}
		else if(marks>=70)
		{
			performance="C grade";
		}
		else if(marks>=60)
		{
			performance="D grade";
		}
		else
		{
			performance="F grade";
		}
	}
	void displayDetails()
	{
		System.out.println("ID of Student: "+id);
		System.out.println("Name of Student: "+name);
		System.out.println("Department of Student: "+dept);
		System.out.println("Class of Student: "+classno);
		System.out.println("Marks of Student: "+marks);
		System.out.println("Projects assigned to Student: "+projectno);
		System.out.println("Performance of Student: "+performance+"\n\n");
	}
} 


//PGStudent class (multi-level inheritance)
class PGStudent extends Student
{
	int thesisstatus;
	PGStudent(int ID,String n,String d,String c,int m,int pg)
	{
		super(ID,n,d,c,m);
		thesisstatus=pg;
	}

	//Implementation of the abstract methods (runtime polymorphism)
	void calculatePerformance()
	{
		if(thesisstatus==0)
		{
			performance="Thesis not complete. Cannot be graded.";
		}
		else if(thesisstatus==1)
		{
			if(marks>=90)
			{
				performance="A+ grade";
			}
			else if(marks>=80)
			{
				performance="A grade";
			}
			else if(marks>=70)
			{
				performance="B grade";
			}
			else if(marks>=60)
			{
				performance="C grade";
			}
			else if(marks>=50)
			{
				performance="D grade";
			}
			else
			{
				performance="F grade";
			}
		}
		else
		{
			performance="Please enter if thesis is complete.";
		}
	}
	void displayDetails()
	{
		System.out.println("ID of PG Student: "+id);
		System.out.println("Name of PG Student: "+name);
		System.out.println("Department of PG Student: "+dept);
		System.out.println("Class of PG Student: "+classno);
		System.out.println("Marks of PG Student: "+marks);
		System.out.println("Projects assigned to PG Student: "+projectno);
		System.out.println("Thesis Status of PG Student: "+thesisstatus);
		System.out.println("Performance of Student: "+performance+"\n\n");
	}
}



//Faculty class
class Faculty extends Person
{
	double salary;
	Faculty(int ID,String n,String d,double s)
	{
		super(ID,n,d);
		salary=s;
	}

	//Implementation of the abstract methods (runtime polymorphism)
	void calculatePerformance()
	{
		if (salary>=100000)
		{
			performance="Upper class";
		}
		else if (salary>=75000)
		{
			performance="Upper middle class";
		}
		else if (salary>=50000)
		{
			performance="Lower middle class";
		}
		else
		{
			performance="Lower class";
		}
	}
	void displayDetails()
	{
		System.out.println("ID of Faculty: "+id);
		System.out.println("Name of Faculty: "+name);
		System.out.println("Department of Faculty: "+dept);
		System.out.println("Salary of Faculty: "+salary);
		System.out.println("Performance of Faculty(based on salary): "+performance+"\n\n");
	}
}



//Assistant Professor class
class AssistantProfessor extends Faculty
{
	double classpasspercent;
	AssistantProfessor(int ID,String n,String d,double s,double cpp)
	{
		super(ID,n,d,s);
		classpasspercent=cpp;
	}

	//Implementation of the abstract methods (runtime polymorphism)
	void calculatePerformance()
	{
		if(classpasspercent>=90)
		{
			performance="Excellent Professor";
		}
		else if(classpasspercent>=80)
		{
			performance="Good Professor";
		}
		else if(classpasspercent>=70)
		{
			performance="Average Professor";
		}
		else if(classpasspercent>=60)
		{
			performance="Below average Professor";
		}
		else
		{
			performance="Bad Professor";
		}
	}
	void displayDetails()
	{
		System.out.println("ID of Assistant Professor: "+id);
		System.out.println("Name of Assistant Professor: "+name);
		System.out.println("Department of Assistant Professor: "+dept);
		System.out.println("Salary of Assistant Professor: "+salary);
		System.out.println("Class Pass Percentage of Assistant Professor: "+classpasspercent+"%");
		System.out.println("Performance of Assistant Professor: "+performance+"\n\n");
	}
	
// Method overloading

// To assign project to a student
	void assignProject(Student s)
	{
		s.projectno=s.projectno+1;
	}
	
//To assign project to a student on basis of marks
	void assignProject(Student s,int rm)
	{
		if(s.marks<=rm)
		{
			s.projectno=s.projectno+1;
		}
		else
		{
		System.out.println("Student has more marks than the required marks.\n");
		}
	}
}



// Research Scholar class
class ResearchScholar extends Person
{
	int researchpaperno;
	ResearchScholar(int ID,String n,String d,int r)
	{
		super(ID,n,d);
		researchpaperno=r;
	}
	
	//Implementation of the abstract methods (runtime polymorphism)
	void calculatePerformance()
	{
		if(researchpaperno>=10)
		{
			performance="Very Experienced Scholar";
		}
		else if(researchpaperno>=8)
		{
			performance="Experienced Scholar";
		}
		else if(researchpaperno>=5)
		{
			performance="Intermediate Scholar";
		}
		else
		{
			performance="Beginner Scholar";
		}
	}
	void displayDetails()
	{
		System.out.println("ID of Research Scholar: "+id);
		System.out.println("Name of Research Scholar: "+name);
		System.out.println("Department Research Scholar: "+dept);
		System.out.println("Number of research papers submitted: "+researchpaperno);
		System.out.println("Performance of Research Scholar: "+performance+"\n\n");
	}
}


// Main class
class program8
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		
		//Initializing variables needed
		int ID,m,r,rm,pg;
		String n,d,c;
		double s,cpp;
		
		//Student object
		System.out.println("Enter ID of Student:");
		ID=sc.nextInt();
		System.out.println("Enter Name of Student:");
		sc.nextLine();
		n=sc.nextLine();
		System.out.println("Enter Department of Student:");
		d=sc.nextLine();
		System.out.println("Enter Class of Student:");
		c=sc.nextLine();
		System.out.println("Enter Marks of Student:");
		m=sc.nextInt();
		System.out.print("\n");
		Student std=new Student(ID,n,d,c,m);
		std.calculatePerformance();
		std.displayDetails();
		
		//PG Student object
		System.out.println("Enter ID of PG Student:");
		ID=sc.nextInt();
		System.out.println("Enter Name of PG Student:");
		sc.nextLine();
		n=sc.nextLine();
		System.out.println("Enter Department of PG Student:");
		d=sc.nextLine();
		System.out.println("Enter Class of PG Student:");
		c=sc.nextLine();
		System.out.println("Enter Marks of PG Student:");
		m=sc.nextInt();
		System.out.println("Is thesis of PG Student complete?(If yes, Enter 1, else enter 0)");
		sc.nextLine();
		pg=sc.nextInt();
		System.out.print("\n");
		PGStudent p=new PGStudent(ID,n,d,c,m,pg);
		p.calculatePerformance();
		p.displayDetails();
		
		//Faculty object
		System.out.println("Enter ID of Faculty:");
		ID=sc.nextInt();
		System.out.println("Enter Name of Faculty:");
		sc.nextLine();
		n=sc.nextLine();
		System.out.println("Enter Department of Faculty:");
		d=sc.nextLine();
		System.out.println("Enter Salary of Faculty:");
		s=sc.nextDouble();
		System.out.print("\n");
		Faculty f=new Faculty(ID,n,d,s);
		f.calculatePerformance();
		f.displayDetails();
		
		//Assistant Professor object
		System.out.println("Enter ID of Assistant Professor:");
		ID=sc.nextInt();
		System.out.println("Enter Name of Assistant Professor:");
		sc.nextLine();
		n=sc.nextLine();
		System.out.println("Enter Department of Assistant Professor:");
		d=sc.nextLine();
		System.out.println("Enter Salary of Assistant Professor:");
		s=sc.nextDouble();
		System.out.println("Enter Class pass percentage of Assistant Professor:");
		cpp=sc.nextDouble();
		System.out.print("\n");
		AssistantProfessor ap=new AssistantProfessor(ID,n,d,s,cpp);
		ap.calculatePerformance();
		ap.displayDetails();
		
		//Using 1st assign project method
		System.out.println("Using assign project on student, the new student details are:");
		ap.assignProject(std);
		std.displayDetails();
		
		//Using 2nd assign project method
		System.out.println("Using assign project on pg student");
		System.out.println("The student will get assigned project only if their marks are less than required marks. Enter the required marks:");
		rm=sc.nextInt();
		ap.assignProject(p,rm);
		System.out.println("The new details of pg student are:");
		p.displayDetails();
		
		//Research Scholar object int ID,String n,String d,int r
		System.out.println("Enter ID of Research Scholar:");
		ID=sc.nextInt();
		System.out.println("Enter Name of Research Scholar:");
		sc.nextLine();
		n=sc.nextLine();
		System.out.println("Enter Department of Research Scholar:");
		d=sc.nextLine();
		System.out.println("Enter Number of research papers submitted by Research Scholar:");
		r=sc.nextInt();
		System.out.print("\n");
		ResearchScholar rs=new ResearchScholar(ID,n,d,r);
		rs.calculatePerformance();
		rs.displayDetails();
		
	}
}
