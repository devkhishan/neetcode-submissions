class Solution {
    record Pair(int pos, int speed) {
        double dist(int target) {
            return (target - pos) / (double)speed;
        }
    }
    
    public int carFleet(int target, int[] position, int[] speed) {

        List<Pair> arr = new ArrayList<>();
        int n = position.length;
        for (int i = 0; i < n; i++) {
            arr.add(new Pair(position[i], speed[i]));
        }

        arr.sort((a,b) -> Integer.compare(b.pos(), a.pos()));

        Deque<Pair> stack = new ArrayDeque<>();
        stack.push(arr.get(0));

        int count = 1;    

        for (int i = 1; i < n; i++) {
            if (!stack.isEmpty() && stack.peek().dist(target) < arr.get(i).dist(target)) {
                count++;
                stack.pop();
            } else continue;
            stack.push(arr.get(i));
        }

        return count;
    }
}
