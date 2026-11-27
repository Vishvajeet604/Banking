package BankInfoDemo;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Scanner;

public class BankDemo3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Object[] accountDetails=new Object[8];
		
		Object[] text= {"Name","Email","ContactNo", "Address","Deposit Amount(Min 500Rs)", "Account Status","Account Type","Creation Time"};
		for (int i=0;i<text.length;i++)
		{
			if (i!=5 && i!=7)
			{
				System.out.println("Enter"+ text[i]);
				if(i==2)
				{
					accountDetails[i]=sc.nextLong();sc.nextLine();
					
				}
				else if (i==4)
				{
					accountDetails[i]=sc.nextDouble();sc.nextLine();
					
				}
				else
				{
					accountDetails[i]=sc.nextLine();
				}
			}
		}
			accountDetails[5]="Active";
			LocalDateTime creation=LocalDateTime.now();
			accountDetails[7]=creation;
			
			System.out.println(Arrays.toString(accountDetails));
	}

}
