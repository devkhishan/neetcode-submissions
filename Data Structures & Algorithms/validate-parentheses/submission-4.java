class Solution {
    public boolean isValid(String s) {
        var map = Map.of(
            ')','(',
            ']','[',
            '}', '{'
        );

        Deque<Character> stack = new ArrayDeque<>();
        for (char ch : s.toCharArray()) {
          
            if (!map.containsKey(ch)) stack.push(ch);
            else if (stack.isEmpty() || stack.pop() != map.get(ch)) return false;
        }

        return stack.isEmpty();
    }
}
