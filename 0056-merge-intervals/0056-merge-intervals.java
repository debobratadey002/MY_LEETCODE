class Solution {
    public int[][] merge(int[][] intervals) {

        // Step 1: Sort intervals by starting value
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        // Step 2: Create ArrayList
        ArrayList<int[]> list = new ArrayList<>();

        // Step 3: Check every interval
        for (int i = 0; i < intervals.length; i++) {

            // If list is empty OR intervals don't overlap
            if (list.isEmpty() ||
                list.get(list.size() - 1)[1] < intervals[i][0]) {

                list.add(intervals[i]);
            }

            else {
                // Merge overlapping intervals
                list.get(list.size() - 1)[1] =
                    Math.max(list.get(list.size() - 1)[1],
                             intervals[i][1]);
            }
        }

        // Step 4: Convert ArrayList into 2D array
        return list.toArray(new int[list.size()][]);
    }
}