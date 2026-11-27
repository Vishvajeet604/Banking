package Banking;

import java.util.Scanner;

public class Bankinfo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter you bank name");
		String bankName = sc.nextLine();
		System.out.println("Enter you contact number");
		long contactNumber = sc.nextLong();
		sc.nextLine();
		System.out.println("Enter you email address");
		String emailAddress = sc.nextLine();
		System.out.println("Enter you bank status");
		boolean activeSatus = sc.nextBoolean();
		
		System.out.println(bankName);
		System.out.println(contactNumber);
		System.out.println(emailAddress);
		System.out.println(activeSatus);
		
	}

}