 import java.util.Scanner;
 class Tictac
 {		
	 public static void main(String[] args)
	 {	Scanner sc = new Scanner(System.in);
			int x,y,turn;
		 String a[][] = new String[3][3];
		 
		 for(turn=1; turn<=9; turn++)
		 {
			 if(turn%2==1)
			 {
				 System.out.print("Player A Turn(Choose box)-> ");
				 x = sc.nextInt();
				 y = sc.nextInt();
				 
				if(a[x][y]==null)
				{
					a[x][y]="X";
				}
				else
				{
					System.out.println("Already filled box chosen, Chance skipped");
				}
			 }
			 else
			 {
				 System.out.print("Player B Turn(Choose box)-> ");
				 x = sc.nextInt();
				 y = sc.nextInt();
				 
				if(a[x][y]==null)
				{
					a[x][y]="O";
				}
				else
				{
					System.out.println("Already filled box chosen, Chance skipped");
				}
			 }
			 
			 if(turn>=5)
			 {
				 if((a[0][0]==a[0][1])&&(a[0][1]==a[0][2])||(a[1][0]==a[1][1])&&(a[1][1]==a[1][2])||(a[2][0]==a[2][1])&&(a[2][1]==a[2][2])||(a[0][0]==a[1][0])&&(a[1][0]==a[2][0])||(a[0][1]==a[1][1])&&(a[1][1]==a[2][1])||(a[0][2]==a[1][2])&&(a[1][2]==a[2][2])||(a[0][0]==a[1][1])&&(a[1][1]==a[2][2])||(a[2][0]==a[1][1])&&(a[1][1]==a[0][2]))
				 {
					if(turn%2==1)
					{
						System.out.println("Player A wins");
						break;
					}
					else
					{
						System.out.println("Player B wins");
						break;
					}
				 }
			 }
		 }
		 
		 if(turn==10)
		 {
			 System.out.println("Game Tied..");
		 }
		 
		 for(int i=0;i<3;i++)
		 {
			 for(int j=0;j<3;j++)
			 {
				 System.out.print(a[i][j]+"  ");
			 }
			 System.out.println();
		 }
	 }
 }