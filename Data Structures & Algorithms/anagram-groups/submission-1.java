class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for (String s : strs) {
            int[] freq = new int[26];
            s.chars().forEach(c -> freq[c - 'a']++);
            if (!map.containsKey(Arrays.toString(freq))) {
                map.put(Arrays.toString(freq), new ArrayList<>());
            }
            map.get(Arrays.toString(freq)).add(s);
        }

        

        return new ArrayList<>(map.values());
    }
}
