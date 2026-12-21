class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
          List<Integer> ans = new ArrayList<>();

        if (words.length == 0) return ans;

        int len = words[0].length();
        int total = words.length;

        Map<String, Integer> need = new HashMap<>();

        for (String word : words) {
            need.put(word, need.getOrDefault(word, 0) + 1);
        }

        for (int offset = 0; offset < len; offset++) {
            int left = offset;
            int right = offset;
            int count = 0;

            Map<String, Integer> have = new HashMap<>();

            while (right + len <= s.length()) {
                String word = s.substring(right, right + len);
                right += len;

                if (!need.containsKey(word)) {
                    have.clear();
                    count = 0;
                    left = right;
                    continue;
                }

                have.put(word, have.getOrDefault(word, 0) + 1);
                count++;

                while (have.get(word) > need.get(word)) {
                    String removed = s.substring(left, left + len);
                    have.put(removed, have.get(removed) - 1);
                    left += len;
                    count--;
                }

                if (count == total) {
                    ans.add(left);

                    String removed = s.substring(left, left + len);
                    have.put(removed, have.get(removed) - 1);
                    left += len;
                    count--;
                }
            }
        }

        return ans;
    }
}