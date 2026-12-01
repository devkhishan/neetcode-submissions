class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int l = 1;
        int r = Arrays.stream(piles).max().getAsInt();

        int res = r;

        while (l <= r) {
            int mid = l + (r - l) / 2;
            long ht = hoursTaken(piles, mid);
            if (ht <= h) {
                res = Math.min(res, mid);
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }

        return res;
    }

    private long hoursTaken(int[] piles, int k) {
        long hours = 0;
        for (int pile : piles) {
            hours += pile / k + (pile % k > 0 ? 1 : 0);
        }
        return hours;
    }
}
