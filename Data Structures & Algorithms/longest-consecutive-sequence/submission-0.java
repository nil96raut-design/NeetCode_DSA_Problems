class Solution {
    public int longestConsecutive(int[] nums) {
        // Step 1: Add all numbers to HashSet
        HashSet<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        // Step 2: Store the longest sequence length
        int longest = 0;

        // Step 3: Check every unique number
        for (int num : set) {

            // Only start counting from the beginning
            if (!set.contains(num - 1)) {

                int current = num;
                int length = 1;

                // Count consecutive numbers
                while (set.contains(current + 1)) {

                    current++;
                    length++;
                }

                // Update longest sequence
                longest = Math.max(longest, length);
            }
        }

        return longest;
    }
}
