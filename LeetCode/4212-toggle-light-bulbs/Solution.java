class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> onBulbs = new HashSet<>();
        
        for (int bulb : bulbs) {
            if (onBulbs.contains(bulb)) {
                onBulbs.remove(bulb); // turn off
            } else {
                onBulbs.add(bulb); // turn on
            }
        }
        
        // Convert set to list and sort
        List<Integer> result = new ArrayList<>(onBulbs);
        Collections.sort(result);
        return result;
    }
}
