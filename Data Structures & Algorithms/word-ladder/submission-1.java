class Solution {
    record Pair(String word, int dist) {};
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> words = new HashSet<>(wordList);
        Queue<Pair> que = new ArrayDeque<>();
        que.offer(new Pair(beginWord, 1));

        while (!que.isEmpty()) {
            Pair curr = que.poll();
            String word = curr.word();
            
            if (word.equals(endWord)) {
                return curr.dist();
            }

            for (int l = 0; l < word.length(); l++) {
                StringBuilder chan = new StringBuilder(word);
                for (int i = 0; i < 26; i++) {
                    chan.setCharAt(l, (char)('a' + i));
                    if (words.contains(chan.toString())) {
                        que.offer(new Pair(chan.toString(), curr.dist() + 1));
                        words.remove(chan.toString());
                    }
                }
            }
        }

        return 0;
    }
}
