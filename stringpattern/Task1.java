//1] Count Consonants in a String 

package stringpattern;

public class Task1 {
	//1] Create a method
	public static int count_Consonants(String str) {
		int count = 0;
		
		//2] Normalization
		str = str.toLowerCase();
		
		//3] Core logic 
		for ( int i = 0 ; i < str.length() ; i++) {
			char ch = str.charAt(i);
			
			//4] Validation
			if( ch != 'a' && ch != 'e' && ch != 'i' && ch != 'o' && ch != 'u') {
				count++;
			}
		}
		System.out.println("The count of consonants in a string are " + count);
		return count;
	}

	public static void main(String[] args) {
		String str = "Utkarsh";
		
		//Function call
		count_Consonants(str);

	}

}
