class Solution {
 
    private String topo(Map<Character, Set<Character>> adj, int n) {
        Map<Character, Integer> inDegree = new HashMap<>();
        
        for (Character key : adj.keySet()) inDegree.put(key, 0);

        for (Character key : adj.keySet()) {
            for (Character sKey : adj.get(key)) {
                inDegree.merge(sKey, 1, Integer::sum);
            }
        }

        Queue<Character> que = new ArrayDeque<>();
        for (Character key : inDegree.keySet()) {
            if (inDegree.get(key) == 0) {
                que.offer(key);
            }
        }

        StringBuilder res = new StringBuilder();
        while (!que.isEmpty()) {
            char curr = que.poll();
            res.append(curr);

            for (char nei :  adj.get(curr)) {
                if(inDegree.merge(nei, -1, Integer::sum) == 0) {
                    que.offer(nei);
                }
            }
        }

        return res.length() == n ? res.toString() : "";
    }

    public String foreignDictionary(String[] words) {
        int n = words.length;

        // create adj
        Map<Character, Set<Character>> adj = new HashMap<>();

        for (String word : words) {
            for (char ch : word.toCharArray()) {
                adj.putIfAbsent(ch, new HashSet<>());
            }
        }

        for (int i = 0; i < n-1; i++) {
            String s1 = words[i];
            String s2 = words[i+1];
            int minSize = Math.min(s1.length(), s2.length());

            if (s1.length() > s2.length() && s1.startsWith(s2)) return "";
            for (int j = 0; j < minSize; j++) {
                if (s1.charAt(j) != s2.charAt(j)) {
                    adj.get(s1.charAt(j)).add(s2.charAt(j));
                    break;
                }
            }
        }

        return topo(adj, adj.size());
    }
}
