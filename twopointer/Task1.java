//1] Check  whether the string is palindrome Ignoring case
package twopointer;

public class Task1 {
	
	//1] Create an method
	public static boolean checkPalinIgnoringCase(String str) {
		
		//2] Two pointer approach
		int left = 0;
		int right = str.length()- 1;
		
		//3] Normalization
		str= str.toLowerCase();
		
		//4] Core logic
		while( left < right) {
			if(str.charAt(left) != str.charAt(right)) {
				return false;
			}
			left++;
			right--;
		}
		
		return true;
		
	}
	
	public static void main(String[] args) {
		
		
	System.out.println( checkPalinIgnoringCase("uttu"));
	System.out.println( checkPalinIgnoringCase("Nitin"));
	System.out.println( checkPalinIgnoringCase("lake"));
		
	}

}
