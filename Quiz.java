 import java.util.Scanner;
 class Quiz
 {
	 public static void main(String[] args)
	 {	String ans;
		int marks=0;
		Scanner sc = new Scanner(System.in);
		Thread t = Thread.currentThread();
		System.out.println();
		System.out.println("Quiz Rules : ");
		System.out.println("~ There are total 5 Question");
		System.out.println("~ All Questions are compulsory to attempt");
		System.out.println("~ Enter only Option in Answer section");
		System.out.println("   eg. A,B,C,D");
		System.out.println("~ No Negative marking for Wrong Answer");
		System.out.println();
		System.out.println("Be Ready..");
		System.out.print("Quiz Starting in ");
		
		try
		{
			for(int i=10; i>=0; i--)
			{	t.sleep(1000);
				System.out.print(i+" ");
			}
		}
		catch(InterruptedException e)
		{
			System.out.println(e);
		}
		System.out.println();
		System.out.println("______________________________________");
		System.out.println();
		
		System.out.println("Q1. What is the Capital City of India?");
		System.out.println();
		System.out.println("A. Mumbai           B. Kolkata");
		System.out.println("C. New Delhi        D. Chennai");
		System.out.println();
		System.out.print("Answer -> ");
		ans = sc.next();
		
		switch(ans)
		{
			case "C" : marks++; System.out.println("Correct Answer...");break;
			default : System.out.println("Wrong..! Correct : C");
		}
		
		System.out.println();
		System.out.println("______________________________________");
		System.out.println();
		
		System.out.println("Q. What is the Currency of India?");
		System.out.println();
		System.out.println("A. Dollar         B. kyat");
		System.out.println("C. Rand           D. Rupees");
		System.out.println();
		System.out.print("Answer -> ");
		ans = sc.next();
		
		switch(ans)
		{
			case "D" : marks++; System.out.println("Correct Answer...");break;
			default : System.out.println("Wrong..! Correct : D");
		}
		
		System.out.println();
		System.out.println("______________________________________");
		System.out.println();
		
		System.out.println("Q3. Operation Sindoor was Response of which terrorist Attack?");
		System.out.println();
		System.out.println("A. Uri Attack         B. Pahalgam Attack");
		System.out.println("C. Pulwama Attack     D. Amarnath Yatra Attack");
		System.out.println();
		System.out.print("Answer -> ");
		ans = sc.next();
		
		switch(ans)
		{
			case "B" : marks++; System.out.println("Correct Answer...");break;
			default : System.out.println("Wrong..! Correct : B");
		}
		
		System.out.println();
		System.out.println("______________________________________");
		System.out.println();
		
		System.out.println("Q4. Which Team won ICC test Championship in 2024?");
		System.out.println();
		System.out.println("A. Australia         B. New Zealand");
		System.out.println("C. india             D. South Africa");
		System.out.println();
		System.out.print("Answer -> ");
		ans = sc.next();
		
		switch(ans)
		{
			case "D" : marks++; System.out.println("Correct Answer...");break;
			default : System.out.println("Wrong..! Correct : D");
		}
		
		System.out.println();
		System.out.println("______________________________________");
		System.out.println();
		
		System.out.println("Q5. What is HNO3?");
		System.out.println();
		System.out.println("A. Sulphuric Acid     B. Hydrochloric Acid");
		System.out.println("C. Nitric Acid        D. Acetic Acid");
		System.out.println();
		System.out.print("Answer -> ");
		ans = sc.next();
		
		switch(ans)
		{
			case "C" : marks++; System.out.println("Correct Answer...");break;
			default : System.out.println("Wrong..! Correct : C");
		}
		
		System.out.println();
		System.out.println("______________________________________");
		System.out.println();
		
		System.out.println("Your Score : "+marks+"/5");
		System.out.println(" Accuracy  : "+(float)((marks*100)/5)+"%");
		System.out.println("See you soon with new exciting Questions...!");
	 }
 }