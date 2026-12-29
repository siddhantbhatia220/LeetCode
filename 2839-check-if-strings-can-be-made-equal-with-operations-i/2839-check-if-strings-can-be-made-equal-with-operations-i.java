class Solution {
    public boolean canBeEqual(String s1, String s2) {
        boolean s02 = s1.charAt(0) == s2.charAt(2) && s1.charAt(2) == s2.charAt(0);
        boolean b02 = s1.charAt(0) == s2.charAt(0) && s1.charAt(2) == s2.charAt(2);
        boolean s13 = s1.charAt(1) == s2.charAt(3) && s1.charAt(3) == s2.charAt(1);
        boolean b13 = s1.charAt(1) == s2.charAt(1) && s1.charAt(3) == s2.charAt(3);
        return (s02 || b02) && (s13 || b13);
    }
}
