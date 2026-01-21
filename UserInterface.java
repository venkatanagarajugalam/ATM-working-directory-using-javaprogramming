package atm;

import java.util.Scanner;

public class UserInterface {
	private static int status;

	public static void main(String[] args) {
		AtmOperationImpl ao=new AtmOperationImpl();
		Scanner s1=new Scanner(System.in);
		int atmnumber=70139937;
		int atmpin=9295;
		System.out.println("ENTER THE ATM NUMBER");
		int atmnum2=s1.nextInt();
		System.out.println("ENTER THE ATM PIN");
		int atmpin2=s1.nextInt();
		if(atmnumber==atmnum2 && atmpin==atmpin2) {
			while(true) {
			System.out.println(" 1.viewbalance\n 2.withdrawAmount\n 3.DepositAmount\n 4.viewMiniStatement\n 5.exit");
			System.out.println("ENTER THE CHOICE:");
			int ch=s1.nextInt();
			if(ch==1) {
				ao.viewbalance();
				
			}
			else if(ch==2) {
				 System.out.println("enter the amount to withdraw");
				 double withdrawAmount=s1.nextDouble();
				 ao.withdrawAmount(withdrawAmount);
			}
			else if(ch==3) {
				System.out.println("ENTER THE AMOUNT TO DEPOSIT");
				 double depositeAmount=s1.nextInt();
				 ao.depositAmount(depositeAmount);
			}
				
			else if(ch==4) {
				ao.viewMiniStatement();
			}
			else if(ch==5)
			{
				System.out.println("COLLECT YOUR ATM CARD\n THANK YOU MY DEAR");
				System.exit(status);
			}
			}
		}
		else {
			System.out.println("WRONG ATM NUM OR PIN");
		}
		
		

	}

}
