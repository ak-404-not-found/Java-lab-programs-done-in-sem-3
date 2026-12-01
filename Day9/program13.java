import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import java.lang.Math;
public class program13 extends Application
{
	public static void main(String args[])
	{
		launch(args);
	}
	
	@Override
	public void start(Stage primaryStage) throws Exception
	{
		VBox vbox=new VBox(10);
		Label l1=new Label("Enter principal amount:");
		TextField tf1=new TextField();
		Label l2=new Label("Enter rate of interest:");
		TextField tf2=new TextField();
		Label l3=new Label("Enter time in years:");
		TextField tf3=new TextField();
		TextField tf4=new TextField();
		TextField tf5=new TextField();
		TextField tf6=new TextField();
		Button btn=new Button("Enter to calculate Simple Interest, Compound Interest, and EMI");
		btn.setOnAction(e->{
					try
					{
					double p=Double.parseDouble(tf1.getText());
					double r=Double.parseDouble(tf2.getText());
					double t=Double.parseDouble(tf3.getText());
					System.out.println(p);
					
					double si=(p*(r/100)*t);
					tf4.setText("Simple Interest: "+String.valueOf(si)+"  Total: "+String.valueOf(si+p));
					int i;
					double exp=Math.pow((1+(r/100)),t);
					double ci=exp*p;
					tf5.setText("Compound Interest: "+String.valueOf(ci-p)+"  Total: "+String.valueOf(ci));
					
					double exp2=Math.pow(1+(r/(12*100)),t*12);
					double emi=(p*(r/(100*12))*exp2);
					emi=emi/(exp2-1);
					if(r==0)
						emi=0;
					tf6.setText("EMI: "+String.valueOf(emi));
					}
					
					catch(NumberFormatException f)
					{
						System.out.println("Enter only numbers.\n");
						tf4.setText("Enter only numbers.");
						tf5.setText("Enter only numbers.");
						tf6.setText("Enter only numbers.");
					}
				   });
		vbox.getChildren().addAll(l1,tf1,l2,tf2,l3,tf3,btn,tf4,tf5,tf6);
		Scene scene=new Scene(vbox,500,300);
		primaryStage.setScene(scene);
		primaryStage.show();
		
	}
}
