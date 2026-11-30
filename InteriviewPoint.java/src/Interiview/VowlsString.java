package Interiview;

public class VowlsString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Are you okay baby";
		int vowls=0;
		System.out.println(str.toLowerCase());
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
				vowls++;
			}
			
		}
		System.out.println(vowls);

	}

}
