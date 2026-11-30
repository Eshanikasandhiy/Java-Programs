package Interiview;
import java.util.Scanner;

public class PalindromNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the value");
		int num=sc.nextInt();
		int original=num;
		int reverse=0;
		while(num>0) {
			int digits=num%10;
			reverse=reverse*10+digits;
			num=num/10;
		}
		System.out.println("The Reverse Ourput is:"+reverse);
		
	if(original==reverse) {
		System.out.println("It is palindrome");
		
	}
	else {
		System.out.println("Not Palindrome");
	}

}
}
