package DatatypesandTypecasting;

import java.util.Scanner;

public class AssignmentOperator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter value1 :");
		int a=sc.nextInt();
		System.out.print("Enter value2 :");
		int b=sc.nextInt();
		
		System.out.println("+= :"+(a+=b));
		System.out.println("a: "+a);
		System.out.println("b: "+b);
		System.out.println("-= :"+(a-=b));
		System.out.println("a: "+a);
		System.out.println("b: "+b);
		System.out.println("*= :"+(a*=b));
		System.out.println("a: "+a);
		System.out.println("b: "+b);
		System.out.println("/= :"+(a/=b));
		System.out.println("a: "+a);
		System.out.println("b: "+b);
		
	}

}
