class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int[] idx = new int[1000001];
        for (int i = 0; i < nums.length; i++) idx[nums[i]] = i;
        for (int[] op : operations) nums[idx[op[1]] = idx[op[0]]] = op[1];
        return nums;
    }
}
