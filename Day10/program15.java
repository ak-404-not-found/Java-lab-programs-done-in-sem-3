import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.sql.*;
import java.util.Scanner;

public class program15 extends Application
{
	public static void main(String[] args) throws Exception
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/library","root","Akashisthebest1!");
		Statement stm=con.createStatement();
		ResultSet rs=null;
		int c=1;
		Scanner sc=new Scanner(System.in);
		String qry;
		while(c!=0)
		{
			System.out.println("Enter 1 to display all books in ascending order of title.");
			System.out.println("Enter 2 to display the details of a given book using book id by gui(can only be used once).");
			System.out.println("Enter 3 to display the details of books belonging to a given category and given author.");
			System.out.println("Enter 4 to delete the details of books published before a given year.");
			System.out.println("Enter 5 to display the total number of books available in each category.");
			System.out.println("Exit occurs after using choice 2.");
			System.out.print("Enter choice:");
			c=sc.nextInt();
			sc.nextLine();

			if(c==1)
			{
				qry="select * from books order by title asc";
				rs=stm.executeQuery(qry);
				while(rs.next())
				{
					System.out.println(rs.getInt("bookid")+"\t"+rs.getString("title")+"\t"+rs.getString("author")+"\t"+rs.getString("category")+"\t"+rs.getInt("yearofpublication")+"\t"+rs.getDouble("price")+"\n\n");
				}
			}
			else if(c==2)
			{
				launch(args);
				System.out.println("Launch can only be used once. Exiting program\n\n");
				break;
			}
			else if(c==3)
			{
				System.out.println("Enter category:");
				String cat=sc.nextLine();
				System.out.println("Enter author name:");
				String aut=sc.nextLine();
				PreparedStatement ps=con.prepareStatement("select * from books where category=? and author=?");
				ps.setString(1,cat);
				ps.setString(2,aut);
				rs=ps.executeQuery();
				while(rs.next())
				{
					System.out.println(rs.getInt("bookid")+"\t"+rs.getString("title")+"\t"+rs.getString("author")+"\t"+rs.getString("category")+"\t"+rs.getInt("yearofpublication")+"\t"+rs.getDouble("price")+"\n\n");
				}
			}
			else if(c==4)
			{
				System.out.println("Enter year to delete the details of books published before that given year:");
				int y=sc.nextInt();
				qry="delete from books where yearofpublication<"+y;
				int count=stm.executeUpdate(qry);
				if(count>0)
					System.out.println("Data deleted successfully !\n\n");
				else
					System.out.println("No matching data to delete.\n\n");
			}
			else if(c==5)
			{
				qry="select category,count(*) as totalbooks from books group by category";
				rs=stm.executeQuery(qry);
				while(rs.next())
				{
					System.out.printf("%-20s %d%n",rs.getString("category"),rs.getInt("totalbooks"));
				}
			}
			else
			{
				System.out.println("Enter valid choice.\n\n");
			}
		}
		if(rs!=null) rs.close();
		stm.close();
		con.close();
	}

	@Override
	public void start(Stage primaryStage) throws Exception
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/library","root","Akashisthebest1!");
		Label l1=new Label("Enter the book id to search:");
		TextField tf1=new TextField();
		Button btn=new Button("Click to find details about entered book id");
		Label l2=new Label();

		btn.setOnAction(e->{
			try
			{
				int n=Integer.parseInt(tf1.getText());
				PreparedStatement ps=con.prepareStatement("select * from books where bookid=?");
				ps.setInt(1,n);
				ResultSet rs=ps.executeQuery();
				if(rs.next())
				{
					String row=rs.getInt("bookid")+"\t"+rs.getString("title")+"\t"+rs.getString("author")+"\t"+rs.getString("category")+"\t"+rs.getInt("yearofpublication")+"\t\t"+rs.getDouble("price");
					System.out.println(row+"\n\n");
					l2.setText(row);
				}
				else
				{
					l2.setText("No book found.");
				}
				rs.close();
				ps.close();
			}
			catch(NumberFormatException f)
			{
				System.out.println("Enter only numbers.\n\n");
				l2.setText("Enter only numbers.");
			}
			catch(SQLException ex)
			{
				l2.setText("Database error: "+ex.getMessage());
			}
		});

		VBox root=new VBox();
		root.getChildren().addAll(l1,tf1,btn,l2);
		Scene scene=new Scene(root,500,150);
		primaryStage.setTitle("Book details of a book id");
		primaryStage.setScene(scene);
		primaryStage.setOnCloseRequest(e->{
			try { con.close(); } catch(SQLException ex) { }
		});
		primaryStage.show();
	}
}