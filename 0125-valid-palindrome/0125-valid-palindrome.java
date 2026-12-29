class Solution {
    public boolean isPalindrome(String s) {
        
        String newS = "";

        for (int i = 0; i < s.length(); i++) {

            char c = s.charAt(i);

            if (Character.isLetterOrDigit(c)) {
                newS += Character.toLowerCase(c);
            }
        } 

        //if (newS.length() == 1) return true;

        for (int i = 0; i < newS.length(); i++) {

            char c1 = newS.charAt(i);
            char c2 = newS.charAt(newS.length() - i - 1);

            if (c1 != c2) {
                return false;
            } 
        }

        return true;
    }
}