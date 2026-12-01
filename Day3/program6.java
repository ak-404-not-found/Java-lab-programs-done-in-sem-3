import java.util.Scanner;
class Student
{
	int rno;
	String name;
	Double CGPA;
	Student()
	{
		this.rno=5;
		this.name="John";
		this.CGPA=9.83;
	}
	Student(int r,String n,Double grade)
	{
		this.rno=r;
		this.name=n;
		this.CGPA=grade;
	}
	void getdetails(int R,String N,Double GRADE)
	{
		this.rno=R;
		this.name=N;
		this.CGPA=GRADE;
	}
	void updategrade(Double newgrade)
	{
		this.CGPA=newgrade;
	}
	void displaystud()
	{
		System.out.println("Student Roll number: "+rno);
		System.out.println("Student Name: "+name);
		System.out.println("Student CGPA: "+CGPA);
	}
}

class program6
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		Student s1=new Student();
		Student s2=new Student(1,"Jacob",8.94);
		System.out.println("Default constructor\n");
		s1.displaystud();
		System.out.println("\nParameterised constructor\n");
		s2.displaystud();
		System.out.println("\nEnter values to update s1\n");
		System.out.print("Enter name of student:");
		String n1=sc.nextLine();
		System.out.print("Enter roll number of student:");
		int r1=sc.nextInt();
		System.out.print("Enter CGPA of student:");
		Double grade1=sc.nextDouble();
		s1.getdetails(r1,n1,grade1);
		System.out.println("\nEnter values to update s2\n");
		System.out.print("Enter name of student:");
		sc.nextLine();
		String n2=sc.nextLine();
		System.out.print("Enter roll number of student:");
		int r2=sc.nextInt();
		System.out.print("Enter CGPA of student:");
		Double grade2=sc.nextDouble();
		s2.getdetails(r2,n2,grade2);
		System.out.println("\nUpdated values of s1\n");
		s1.displaystud();
		System.out.println("\nUpdated values of s2\n");
		s2.displaystud();
		System.out.print("\nEnter new cgpa to update in s1: ");
		double newgrade1=sc.nextDouble();
		s1.updategrade(newgrade1);
		System.out.print("\nEnter new cgpa to update in s2: ");
		double newgrade2=sc.nextDouble();
		s2.updategrade(newgrade2);
		System.out.println("\nUpdated values of s1\n");
		s1.displaystud();
		System.out.println("\nUpdated values of s2\n");
		s2.displaystud();
	}
}
