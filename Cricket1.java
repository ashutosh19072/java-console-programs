import java.util.Scanner;

class inning
{
	static Scanner sc = new Scanner(System.in);
	
	int play(int totalOver)
	{
		
		int ball=0,run=0,temp,wicket=0,ch;
		double over,rate=0.0,ofooter=0.0,oheader=0.0;
		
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
			
			return run;
	}
}

class Cricket1
{	
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Overs : ");
		int overs = sc.nextInt();
		
		System.out.println();
		System.out.println("---------- "+overs+" Overs Match ----------");
		System.out.println();
		
		System.out.println("---------- Inning - Team A ----------");
		System.out.println();
		
		inning i1 = new inning();
		int i1Run = i1.play(overs);
		
		System.out.println("---------- Inning - Team B ----------");
		System.out.println();
		
		inning i2 = new inning();
		int i2Run = i2.play(overs);
		
		if(i1Run > i2Run)
			System.out.println("Wooohoo... Team A Won...!");
		
		else if(i1Run < i2Run)
			System.out.println("Congrats... Team B Won...!");
		
		else
			System.out.println("Match Tied...!");
		
	}

}