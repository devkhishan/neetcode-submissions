class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        Deque<int[]> stack = new ArrayDeque<>();
        int[] res = new int[n];

        for (int i = n-1; i >= 0; --i) {
            while (!stack.isEmpty() && stack.peek()[1] <= temperatures[i]) {
                stack.pop();
            }
            if (!stack.isEmpty()) res[i] = stack.peek()[0] - i;
            stack.push(new int[]{i, temperatures[i]});
        }

        return res;
    }
}
