class Solution {
    public int[] twoSum(int[] nums, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<nums.length; i++){
            // Find the required number
            int complement = target - nums[i];

            // Check the whether we have seen it or not
            if(map.containsKey(complement)){
                return new int[]{map.get(complement), i};
            }
            // Remember the current number and index
            map.put(nums[i], i);
        }
        return new int[]{};
        
    }
}
