class Solution {
    public boolean isPrefixString(String s, String[] words) {
         StringBuilder sb = new StringBuilder();

        for (String st : words) {
            sb.append(st);

            if (!s.startsWith(sb.toString())) {
                return false;
            }

            if (sb.length() == s.length()) {
                return true;
            }

            if (sb.length() > s.length()) {
                return false;
            }
        }

        return false;
    }
}