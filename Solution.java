class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int i = 0; i < arr.length; ++i) {
            int num = arr[i];
            counts.merge(num, 1, (prev, one) -> prev + one);
        }
        Set<Integer> occurrences = new HashSet<>();
        for (int count : counts.values()) {
            if (occurrences.contains(count)) {
                return false;
            }
            occurrences.add(count);
        }
        return true;
    }
}
