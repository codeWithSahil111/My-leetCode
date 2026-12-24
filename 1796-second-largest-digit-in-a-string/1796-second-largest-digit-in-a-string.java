class Solution {
    public int secondHighest(String s) {
        int fl = -1;
        int sl = -1;

        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                int temp = c - '0';

                if (temp > fl) {
                    sl = fl;
                    fl = temp;
                } else if (temp > sl && temp < fl) {
                    sl = temp;
                }
            }
        }
        return sl;
    }
}