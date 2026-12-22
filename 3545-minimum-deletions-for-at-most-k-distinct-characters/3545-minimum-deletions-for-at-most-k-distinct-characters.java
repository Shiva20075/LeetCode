class Solution {
    public int minDeletion(String s, int k) {

        Map<Character, Integer> m = new HashMap<>();

        for (char ch : s.toCharArray()) {
            if (m.containsKey(ch)) {
                m.put(ch, m.get(ch) + 1);
            } 
            else {
                m.put(ch, 1);
            }
        }

        int deletions = 0;

        while (m.size() > k) {

            int min = Integer.MAX_VALUE;
            char minChar = ' ';

            for (char ch : m.keySet()) {
                if (m.get(ch) < min) {
                    min = m.get(ch);
                    minChar = ch;
                }
            }

            deletions += min;
            m.remove(minChar);
        }

        return deletions;
    }
}
