class Solution {
    public int longestGoodSubsequence(int[] nums) {
        double ans =Math.ceil((nums.length + 1)/2);
        return (int) ans;
    }
}