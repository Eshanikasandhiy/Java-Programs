package Interiview;
import java.util.Scanner;

public class conditionLargest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter A value");
		int a=sc.nextInt();
		System.out.println("Enter B value ");
		int b=sc.nextInt();
		System.out.println("Enter c value");
		int c=sc.nextInt();
		if(a>b&& a>c) {
			System.out.println("A is Greater than");
		}
		else if(b>a && b>c) {
			System.out.println("B is Greater than");
		}
		else {
			System.out.println("C is Greater than");
		}

	}

}
