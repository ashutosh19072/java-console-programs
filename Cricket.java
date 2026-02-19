import java.util.Scanner;

class Cricket
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		int totalOver;//i1Run=0,i2Run=0,i1Wicket=0,i2Wicket=0;
		int ball=0,run=0,temp,wicket=0,ch;
		double over,rate=0.0,ofooter=0.0,oheader=0.0;
		
		System.out.print("Enter Overs : ");
		totalOver = sc.nextInt();
		
		System.out.println("---------- "+totalOver+" Overs Match ----------");
		System.out.println();
		
		/*for(int i=1;i<=2;i++)
		{
			System.out.println("Inning - "+i);
			System.out.println();*/
			
		do
		{
			
		System.out.print("Enter Run : ");
		temp = sc.nextInt();
		run+=temp;
		ball++;
		
		over = (1/6.0)*ball;
		
		rate = run/over;
		
			ofooter=(ball%6)/10.0;				// to display overs like -> 3.2 Overs
			oheader=(ball-(ball%6))/6.0;
			
			
		if(temp!=3 && temp!=4 && temp!=6)
		{
			System.out.print("Wicket Fallen?(1/0) : ");
			ch = sc.nextInt();
		
			if(ch==1)
			{wicket++;}
		}
		
		
		System.out.println("Runrate : "+rate);
		System.out.println("Over : "+(oheader+ofooter));
		System.out.println();
		if((oheader+ofooter)%1.0==0.0)
		{	System.out.println("--------------------------------------------------");
			System.out.println("Score : "+run+" / "+wicket+"  |  Overs : "+(oheader+ofooter)+"  |  Runrate : "+rate);
			System.out.println("--------------------------------------------------");}
		System.out.println();
		
		}while(over<totalOver && wicket<10);
		
	
			System.out.println("-------------- Innings Summary ------------------");
			System.out.println("Score : "+run+" / "+wicket+"  |  Overs : "+(oheader+ofooter)+"  |  Runrate : "+rate);
			System.out.println("-------------------------------------------------");
			System.out.println();
		
	}

}