// abstract class count which holds static variable count to count the sum of total number of all items in inventory.
abstract class count
{
	public static int count=0;
}

//class Inventory which extends to count class for access to the static int variable.
class Inventory extends count
{
	int order;
	int no;
	double price;

	//parameterized constructor to accept the order number, the amount in stock, and price of each item.
	Inventory(int o,int n,double p)
	{
		order=o;
		no=n;
		price=p;
		count=count+n;
		displayNum();
	}

	//displayNum() function which displays the details of an item.
	void displayNum()
	{
		System.out.println("Product "+order+" has "+no+" items in inventory and each item costs "+price+" dollars.\n\n");
		System.out.println("There are "+count+" total items in inventory.\n\n");
	}

	//synchronized function updateInventory() which accepts an integer amount and adds it. The message for subtraction occurs if amount is a negative number.
	synchronized void updateInventory(int amount)
	{

		// if inputted amount to delete is greater than existing stock of item.
		if((-amount)>no)
		{
			System.out.println("The amount to be deleted does not exist in inventory of product "+order+". Thus the number of items remain unchanged.\n");
		}

		else
		{
			//if amount is positive items are added to stock.
			if(amount>=0)
			{
				System.out.println(amount+" items are added to the inventory of product "+order+".\n");
			}

			//if amount is negative items are removed from stock.
			else
			{
				System.out.println((-amount)+" items are removed from inventory of product "+order+".\n");
			}

			no=no+amount;
			count=count+amount;
			displayNum();
		}
	}
}

//producer class
class producer implements Runnable
{
	int amount;
	Inventory inv;
	//parameterized constructor which accepts inventory object and amount of items to add.
	producer(Inventory i,int amt)
	{
		inv=i;
		this.amount=amt;

		//starts the thread by creating Thread object and using Thread(this) to call the object created.
		new Thread(this).start();
	}
	public void run()
	{
		//try and catch block to catch errors that may occur if sleep() is used.
		try
		{
			Thread.sleep(1000);
		}
		catch(InterruptedException e)
		{
			System.out.println("Error in sleep.\n");
		}
		inv.updateInventory(amount);

	}
	
}

//consumer class
class consumer implements Runnable
{
	int amount;
	Inventory inv;

	//parameterized constructor which accepts inventory object and amount of items to delete.
	consumer(Inventory i,int amt)
	{
		inv=i;
		this.amount=amt;

		//starts the thread by creating Thread object and using Thread(this) to call the object created.
		new Thread(this).start();
	}
	public void run()
	{
		//try and catch block to catch errors that may occur if sleep() is used.
		try
		{
			Thread.sleep(2000); //consumer class objects sleep for longer period to let producer class objects run first.
		}
		catch(InterruptedException e)
		{
			System.out.println("Error in sleep.\n");
		}
		inv.updateInventory(-amount);

	
	}
}

class program12
{
	public static void main(String args[])
	{
		//Two items pen and car are created as objects of inventory.
		Inventory pen=new Inventory(1,10,12.0);
		Inventory car=new Inventory(2,2,100000.99);
		
		//producer and consumer objects are created and initialised.
		producer t1,t3;
		consumer t2,t4,t5;
		t1=new producer(pen,30);
		t3=new producer(car,2);
		t2=new consumer(pen,20);
		t4=new consumer(car,3);
		t5=new consumer(pen,30);
	}
}
