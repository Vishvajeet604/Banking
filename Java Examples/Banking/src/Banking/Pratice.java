package Banking;

import java.util.Scanner;

public class Pratice {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter age");
		int age=sc.nextInt();
		System.out.println("Enter Marks");
		double marks=sc.nextDouble();
		System.out.println( "Enter Attendence");
		double attendence =sc.nextDouble();
		
		
		if(age>=18 && marks>=60 && attendence>=75) {
			System.out.println("Learner is eligible for campus drive");
			
		}else {
			System.out.println("Learner is not eligible");
		}
 		
		
		

	}

}