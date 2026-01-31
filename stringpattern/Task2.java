//2]Count Upper case and Lower case in a String
package stringpattern;

public class Task2 {
	//1] Create a method 
	public static int countUpperAndLower(String str) {
		int uppercase = 0;
		int lowercase = 0;
		
		//2] Core logic 
		for( int i = 0 ; i < str.length() ; i++) {
			char ch = str.charAt(i);
			
			//3] Validation
			if( ch >= 'a' && ch <= 'z') {
				lowercase++;
			}
			else if (ch >= 'A' && ch <= 'Z') {
				uppercase++;
			}
		}
		System.out.println("The count of lower case are " + lowercase);
		System.out.println("The count of upper case are " + uppercase);
		
		return lowercase;
		
		
	}
	
	public static void main(String[] args) {
		String str = "UTTkaRs";
		countUpperAndLower(str);
	}

}
