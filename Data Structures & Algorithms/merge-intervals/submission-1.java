class Solution {
    public int[][] merge(int[][] intervals) {
        List<int[]> result = new ArrayList<>();
        Arrays.sort(intervals, Comparator.comparingInt(x -> x[1]));

        for (int[] num : intervals) {
            if (result.isEmpty() || num[0] > result.get(result.size() - 1)[1]) {
                result.add(num.clone());
            } else {
                int[] last = result.get(result.size() - 1);
                last[1] = Math.max(last[1], num[1]);
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
