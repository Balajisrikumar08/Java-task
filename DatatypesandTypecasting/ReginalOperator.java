package DatatypesandTypecasting;

import java.util.Scanner;

public class ReginalOperator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter value1 :");
		int a=sc.nextInt();
		System.out.print("Enter value2 :");
		int b=sc.nextInt();
		if(a==b) {
			System.out.println("Both A and B are equals");
		}
		else if(a>b){
			System.out.println("A is greater");
		}
		else if(b>a){
			System.out.println("b is greater");
		}
		else{
			System.out.println("invalid input");
		}
	}
	

}
