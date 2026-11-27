package BankInfoDemo;


import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Scanner;


public class BankDemo2 {
	public static void main(String[] args) {
		
	
		
		Object[] accountDetails=new Object[8];
		Object[] text= {"Name","Email","ContactNo","Address","Deposit Amount (Min 500Rs)","Account Status","Account Type","CreationTime"};
		
		LocalDateTime txDateTime=LocalDateTime.now();
		String txType;
		double txAmount=0.0;
		char txStatus='S';
		
		
		Object[] allTxStatement=new Object[1];
		int txCounter=0;
		LocalDateTime creation;


		char repeatMenu='N';
		Scanner sc=new Scanner(System.in);
		
		do
		{
		
		System.out.println("Select the choice:"); 
		System.out.println("1. Create Account");
		System.out.println("2. Withdrawal Amount");
		System.out.println("3. Deposit Amount");
		System.out.println("4. View Statement");
		System.out.println("5. Exit");
		
		System.out.println("Enter your choice:");
		
		
		int option=sc.nextInt(); sc.nextLine();
		
		String msg=switch(option)
		{
		case 1 -> 
		{
			for(int i=0;i<text.length;i++)
			{
				
			if(i== 5 || i==7)
			{
				continue;
			}
			
			System.out.println("Enter "+text[i]);
			if(i==2)
			{
			accountDetails[i]=sc.nextLong();sc.nextLine();
			}
			else if(i==4)
			{
				accountDetails[i]=sc.nextDouble();sc.nextLine();
			}
			else
			{
				accountDetails[i]=sc.nextLine();
			}
			
			}
			
			accountDetails[5]="Active";
			creation=LocalDateTime.now();
			accountDetails[7]=creation;
			
			txDateTime=creation;
			txType="CR";
			txAmount=(double)accountDetails[4];
			txStatus='S';
			
			//txStatement= {txDateTime,txType, txAmount, txStatus};
			Object[] txStatement= new Object[4];
			txStatement[0]=txDateTime;
			txStatement[1]=txType;
			txStatement[2]=txAmount;
			txStatement[3]=txStatus;
			
			txCounter++;
			allTxStatement[txCounter-1]=txStatement;
			
			System.out.println(Arrays.toString(accountDetails));
			
			yield "Account Created Successfully!";
		}
		
		
			//System.out.println("Create Account is under construction");
			
		
		case 2 -> {
			//
			//System.out.println("Withdrawal Amount is under construction");
			System.out.println("Enter the Amount for Withdrawal:");
			txAmount=sc.nextDouble(); sc.nextLine();
			
			txType="DR";
			creation=LocalDateTime.now();
			txDateTime=creation;
			


			
			allTxStatement =Arrays.copyOf(allTxStatement, allTxStatement.length+1);
			
			//txStatement= {txDateTime,txType, txAmount, txStatus};
			Object[] txStatement= new Object[4];
			txStatement[0]=txDateTime;
			txStatement[1]=txType;
			txStatement[2]=txAmount;
			txStatement[3]=txStatus;
			
			txCounter++;
			
			allTxStatement[txCounter-1]=txStatement;
			
			accountDetails[4]=(double)accountDetails[4]-txAmount;
			
			System.out.println("Account Balance:"+accountDetails[4]);
			
			yield "Withdrawal Amount is Successful!";
		}
		
			
		
		
		case 3 ->{
			//
			//System.out.println("Deposit Amount is under construction");
			System.out.println("Enter the Amount for Deposit:");
			txAmount=sc.nextDouble(); sc.nextLine();
			
			txType="CR";
			creation=LocalDateTime.now();
			txDateTime=creation;
			
	
			
		
			
			allTxStatement =Arrays.copyOf(allTxStatement, allTxStatement.length+1);
			//txStatement= {txDateTime,txType, txAmount, txStatus};
			Object[] txStatement= new Object[4];
			txStatement[0]=txDateTime;
			txStatement[1]=txType;
			txStatement[2]=txAmount;
			txStatement[3]=txStatus;
			txCounter++;
			
			allTxStatement[txCounter-1]=txStatement;
			
			accountDetails[4]=(double)accountDetails[4]+txAmount;
			
			System.out.println("Account Balance:"+accountDetails[4]);
			
			yield "Deposit Amount is Successful!";
		}
		case 4 -> {
			System.out.println(Arrays.deepToString(allTxStatement));
			yield "Showing Statement of the Account";
		}
			//System.out.println("view statement is under construction");
		
		case 5 -> {
			System.exit(0);
			yield "System Exit";
		}
		default -> "Invalid Input try again!";
			//System.out.println("");
		
		
		};
		
		System.out.println(msg);
		System.out.println("Do you wish to continue (Y/N):");
		repeatMenu=sc.nextLine().toUpperCase().charAt(0);
		
		}while(repeatMenu=='Y');
	}
}