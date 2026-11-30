package Interiview;
import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the value:");
		int fact=1;
		int n=5;
		for(int i=1;i<=n;i++) {
			fact=fact*i;
			
		}
		System.out.println(fact);
	}

}
