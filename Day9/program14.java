import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import java.lang.Math;
public class program14 extends Application
{
	public static void main(String args[])
	{
		launch(args);
	}
	
	@Override
	public void start(Stage primaryStage) throws Exception
	{
		VBox vbox=new VBox(10);
		Label l1=new Label("Enter number:");
		TextField tf1=new TextField();
		Button btn=new Button("Enter to check if number is armstrong.");
		TextField tf2=new TextField();
		btn.setOnAction(e->{
					try
					{
						int n=Integer.parseInt(tf1.getText());
						int num=n,c=0;
						if(n==0)
						{
							tf2.setText(String.valueOf(n)+" is an armstrong number.");
						}
						while(num!=0)
						{	
							num=num/10;
							c++;
						}
						num=n;
						int i;
						double cnum,sum=0;;
						for(i=0;i<c;i++)
						{
							cnum=Math.pow(num%10,c);
							num=num/10;
							sum=sum+cnum;
						}
						if(sum==n)
							tf2.setText(String.valueOf(n)+" is an armstrong number.");
						else
						{
							double f=1;
							for(i=1;i<=n;i++)
								f=f*i;
							tf2.setText(String.valueOf(n)+" is not an armstrong number.  Factorial of "+String.valueOf(n)+" is: "+String.valueOf(f));
						}
					}
					catch(NumberFormatException f)
					{
						System.out.println("Enter only numbers.\n");
						tf2.setText("Enter only numbers.");
					}
						
				});
		vbox.getChildren().addAll(l1,tf1,btn,tf2);
		Scene scene=new Scene(vbox,500,300);
		primaryStage.setScene(scene);
		primaryStage.show();
	}
}
