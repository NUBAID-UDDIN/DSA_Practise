class Solution {
    public boolean judgeSquareSum(int c) {
        long target = c;
        long left = 0;
        long right = (long) Math.sqrt(target);

        while (left <= right) {
            long sum = left * left + right * right;
            if (sum == target) {
                return true;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        return false;
    }
}
