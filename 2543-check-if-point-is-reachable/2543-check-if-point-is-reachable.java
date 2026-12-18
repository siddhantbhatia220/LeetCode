class Solution {
    public boolean isReachable(int targetX, int targetY) {
        while (targetY != 0) {
            int tmp = targetX % targetY;
            targetX = targetY;
            targetY = tmp;
        }
        return Integer.bitCount(targetX) == 1;
    }
}