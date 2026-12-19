class Solution {
    public int countPartitions(int[] a) {
        int sum = 0;
        for (int num : a) {
            sum += num;
        }
        return sum % 2 == 0 ? a.length - 1 : 0;
    }
}
