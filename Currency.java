import java.util.Scanner;
class Currency
{	
	static Scanner sc = new Scanner(System.in);
	
	static void i2u()
	{
		System.out.print("Enter Currency in INR : ");
		double inr = sc.nextDouble();
		System.out.println(inr+" Indian Rupees = "+(inr*0.011)+" US Dollars");
	}
	
	static void i2p()
	{
		System.out.print("Enter Currency in INR : ");
		double inr = sc.nextDouble();
		System.out.println(inr+" Indian Rupees = "+(inr*3.18)+" Pakistani Rupees");
	}
	
	static void i2c()
	{
		System.out.print("Enter Currency in INR : ");
		double inr = sc.nextDouble();
		System.out.println(inr+" Indian Rupees = "+(inr*0.08)+" Chinese Yuan");
	}

	public static void main(String[] args)
	{	int choice;
		do
		{
			System.out.println("------ Currency Converter ------");
			System.out.println("1. INR(India) to US Dollars(USA)");
			System.out.println("2. INR(India) to PKR(Pakistan)");
			System.out.println("3. INR(India) to YUAN(China)");
			System.out.println("4. Exit");
			System.out.println("--------------------------------");
			System.out.print("Enter Your Choice -> ");
			choice = sc.nextInt();
		
		switch(choice)
		{
			case 1 : i2u(); break;
			case 2 : i2p(); break;
			case 3 : i2c(); break;
			case 4 : break;
			default : System.out.println("Invalid Choice, try again.");
		}
		}while(choice!=4);
	}
}