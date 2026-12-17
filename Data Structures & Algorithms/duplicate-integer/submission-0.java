class Solution {
    public boolean hasDuplicate(int[] nums) {
        // Creation of Hashset
        // Stored previosly visited numbers
        HashSet<Integer> set = new HashSet<>();

        // Traverse the array
        for(int n:nums){
            // Check if number is already exists return true
            if(set.contains(n)){
                return true;
            }
            // Store the number
            set.add(n);
        }
        // No duplicate found
        return false;
    }
}