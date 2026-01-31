//2] Reverse the Strings
package twopointer;

public class Task2 {
	public static void main(String[] args) {
		
		System.out.println(reverseString("HEllo"));

	}
	
	//1] Create an method
	public static String reverseString (String str) {
		
		//2] Two pointer approach
		int left = 0;
		int right = str.length()-1;
		
		
		//3]normalization 
		
		char res[] = str.toCharArray();
		
		//core logic
		while(left < right) {
			char temp = res[left];
			res[left] = res[right];
			res[right] = temp;
			
			left++;
			right--;
			
		}
		return new String(res);
		
	}

}
