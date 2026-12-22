class Solution {

    public String encode(List<String> strs) {
        StringBuilder result = new StringBuilder();

        for (String str : strs) {

            // Store length
            result.append(str.length());

            // Store separator
            result.append("#");

            // Store actual string
            result.append(str);
        }

        return result.toString();
    }

    public List<String> decode(String str) {
         List<String> result = new ArrayList<>();

        int i = 0;

        while (i < str.length()) {

            // Find separator
            int j = i;

            while (str.charAt(j) != '#') {
                j++;
            }

            // Extract length
            int length = Integer.parseInt(str.substring(i, j));

            // Skip #
            j++;

            // Extract original string
            String decodedString = str.substring(j, j + length);

            // Add to result
            result.add(decodedString);

            // Move to next encoded string
            i = j + length;
        }

        return result;
    }
}
