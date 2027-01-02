class Solution {
    public int secondHighest(String s) {

        Set<Integer> l = new TreeSet<>();

        for (int i = 0; i < s.length(); i++) {

            char c = s.charAt(i);

            if (Character.isDigit(c)) {
                l.add(c - '0');
            }
        }

        if (l.size() < 2) {
            return -1;
        }

       int first = - 1;
       int second = -1;

       for (int val : l) {
            second = first;
            first = val;
       }

       return second;
    }
}