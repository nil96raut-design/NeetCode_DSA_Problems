class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // Create HashMap
        Map<String, List<String>> map = new HashMap<>();

        // Traverse every string
        for (String s : strs) {

            // Create frequency array
            int[] count = new int[26];

            // Count each character
            for (char c : s.toCharArray()) {
                count[c - 'a']++;
            }

            // Convert frequency array into String key
            String key = Arrays.toString(count);

            // Create new group if key doesn't exist
            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }

            // Add string to its group
            map.get(key).add(s);
        }

        // Return all groups
        return new ArrayList<>(map.values());
    
    }
}
