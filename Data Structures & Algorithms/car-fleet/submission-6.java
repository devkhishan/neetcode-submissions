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

        arr.sort((a,b) -> Integer.compare(a.pos(), b.pos()));

        Deque<Pair> stack = new ArrayDeque<>();
 

        int count = 1;    

        for (int i = n-1; i >= 0; i--) {
            double time = arr.get(i).dist(target);
            if (stack.isEmpty() || time > stack.peek().dist(target)) stack.push(arr.get(i));
        }

        return stack.size();
    }
}
