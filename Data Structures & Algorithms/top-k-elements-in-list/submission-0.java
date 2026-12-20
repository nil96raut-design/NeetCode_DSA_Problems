class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // Step 1: Count frequency using HashMap
        Map<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Step 2: Create frequency buckets
        List<List<Integer>> buckets = new ArrayList<>();

        for (int i = 0; i <= nums.length; i++) {
            buckets.add(new ArrayList<>());
        }

        // Step 3: Put numbers into their frequency buckets
        for (int num : map.keySet()) {

            int freq = map.get(num);

            buckets.get(freq).add(num);
        }

        // Step 4: Collect k most frequent numbers
        int[] result = new int[k];
        int index = 0;

        for (int i = nums.length; i >= 1; i--) {

            for (int num : buckets.get(i)) {

                result[index] = num;
                index++;

                if (index == k) {
                    return result;
                }
            }
        }

        return result;
    }
}
