class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        
        boolean isOn[] = new boolean[101];

        for (int bulb : bulbs) {
            isOn[bulb] = !isOn[bulb];
        }

        List<Integer> onBulbs = new ArrayList<>();
        int count = 0;

        for (boolean b : isOn) {

            count++;

            if (b) {
                onBulbs.add(count-1);
            }
        } 

        Collections.sort(onBulbs);
        return onBulbs;
    }
}