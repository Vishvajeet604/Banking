package BankInfoDemo;
import java.util.Scanner;
public class BankDemo1 {

	public static void main(String[] args) {
		System.out.println ("Select the choice");
		System.out.println ("1. Create Account");
		System.out.println ("2. Widraw Amount");
		System.out.println ("3. Deposit Account");
		System.out.println ("4. View Statement");
		System.out.println ("5. Exit");
		
		System.out.println ("Enter your choice:");
		Scanner sc=new Scanner(System.in);
		
		int option=sc.nextInt();sc.nextLine();
		switch (option)
		{case 1: { 
			System.out.println("Create Accout Process under constrution");
			break;
		}
		case 2:{
			System.out.println("Widraw Process under constrution");
			break;
		}
		case 3:{
			System.out.println("Deposit  Process under constrution");
			break;
		}
		case 4:{
			System.exit(0);
			break;
			
		}
		default:{
			System.out.println("Invalid Input! Try Again");
			break;
		}
		
		}	

	}

}
