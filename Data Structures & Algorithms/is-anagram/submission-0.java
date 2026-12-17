class Solution {
    public boolean isAnagram(String s, String t) {
        // Steps 1: Check lengths 
        if(s.length() != t.length()){
            return false;
        }

        // Step 2: Create a frquency of array
        int[] count = new int[26];

        // step 3: Count character start in s
        for(int i=0; i<s.length(); i++){
            count[s.charAt(i) - 'a']++;
        }

        // step 4: decrease the character in t
        for(int i=0; i<t.length(); i++){
            count[t.charAt(i) - 'a']--;
        }

        // step 5: check whether all frequency are zero
        for(int i=0; i<26; i++){
            if(count[i] != 0){
                return false;
            }
        }
        return true;
    }

}
