class Solution {
    public String largestOddNumber(String num) {
        String largOdd = "";

        for (int i = num.length() - 1; i >= 0; i--) {
            if ((num.charAt(i) - '0') % 2 == 1) {
                largOdd = num.substring(0, i + 1);
                break;
            }
        }
        return largOdd;
    }
}