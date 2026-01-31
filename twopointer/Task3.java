//3] Check whether the string is palindrome Ignoring special symbols
package twopointer;

public class Task3 {

    public static void main(String[] args) {
        String str = "Mad@am";
        System.out.println(checkPalinIgnoringSpecialSymbols(str));
    }

    //1] Create an  Method
    public static boolean checkPalinIgnoringSpecialSymbols(String str) {

    	//2] Two pointer approach
        int left = 0;
        int right = str.length() - 1;

        //3] Normalization
        str = str.toLowerCase();

        //4] Core logic
        while (left < right) {

            //5]skip special characters from left
            if (!Character.isLetterOrDigit(str.charAt(left))) {
                left++;
                continue;
            }

            //6]skip special characters from right
            if (!Character.isLetterOrDigit(str.charAt(right))) {
                right--;
                continue;
            }

            //7] compare valid characters
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}
