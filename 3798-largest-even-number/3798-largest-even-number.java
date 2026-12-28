class Solution {
    public String largestEven(String s) {
        String largEven = "";

        for (int i = s.length() - 1; i >= 0; i--) {
            if ((s.charAt(i) - '0') % 2 == 0) {
                largEven = s.substring(0, i + 1);
                break;
            }
        }
        return largEven;
    }
}