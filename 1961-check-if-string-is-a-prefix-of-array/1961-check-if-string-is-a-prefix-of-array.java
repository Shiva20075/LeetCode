class Solution {
    public boolean isPrefixString(String s, String[] words) {
        
        String str = "";

        for (int i = 0; i < words.length; i++) {
            for (int j = 0; j <= i; j++) {
                str += words[j];
            }

            if (str.equals(s)) {
                return true;
            }

            str = "";
        }

        return false;
    }
}