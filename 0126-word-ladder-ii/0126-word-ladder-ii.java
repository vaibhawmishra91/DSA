import java.util.*;

class Solution {
    public List<List<String>> findLadders(
            String beginWord,
            String endWord,
            List<String> wordList) {

        List<List<String>> answer = new ArrayList<>();
        Set<String> words = new HashSet<>(wordList);

        if (!words.contains(endWord)) return answer;

        Map<String, List<String>> parent = new HashMap<>();
        Queue<String> queue = new LinkedList<>();

        queue.offer(beginWord);
        words.remove(beginWord);

        boolean found = false;

        while (!queue.isEmpty() && !found) {
            int size = queue.size();
            Set<String> level = new HashSet<>();

            for (int k = 0; k < size; k++) {
                String current = queue.poll();
                char[] chars = current.toCharArray();

                for (int i = 0; i < chars.length; i++) {
                    char old = chars[i];

                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == old) continue;

                        chars[i] = c;
                        String next = new String(chars);

                        if (words.contains(next)) {
                            parent.computeIfAbsent(next,
                                    x -> new ArrayList<>()).add(current);

                            if (level.add(next)) queue.offer(next);
                            if (next.equals(endWord)) found = true;
                        }
                    }

                    chars[i] = old;
                }
            }

            words.removeAll(level);
        }

        if (found) {
            List<String> path = new ArrayList<>();
            path.add(endWord);
            build(endWord, beginWord, parent, path, answer);
        }

        return answer;
    }

    private void build(
            String word,
            String beginWord,
            Map<String, List<String>> parent,
            List<String> path,
            List<List<String>> answer) {

        if (word.equals(beginWord)) {
            List<String> result = new ArrayList<>(path);
            Collections.reverse(result);
            answer.add(result);
            return;
        }

        for (String previous : parent.get(word)) {
            path.add(previous);
            build(previous, beginWord, parent, path, answer);
            path.remove(path.size() - 1);
        }
    }
}