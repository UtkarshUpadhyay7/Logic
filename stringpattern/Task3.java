//3] Count Digits in a String
package stringpattern;

public class Task3 {

	public static void main(String[] args) {
		System.out.println(Checkcase("uttu7718"));

	}
	//1] Create an method 
	public static int Checkcase(String str) {
		int digit=0;
		
		//2] Core logic 
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			//validation 
			if(ch >='0' && ch <='9') {
				digit++;
			}
		}
		return digit;
	}

}