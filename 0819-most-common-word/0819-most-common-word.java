class Solution {
    public String mostCommonWord(String paragraph, String[] banned) {
         paragraph = paragraph.toLowerCase();

        String[] wordsArray = paragraph.split("[^a-z]+");

        HashSet<String> set = new HashSet<>();

        for(String s : banned){
            set.add(s);
        }

        HashMap<String, Integer> map = new HashMap<>();

        String ans = "";
        int maxFreq = 0;

        for(String s : wordsArray){

            if(s.isEmpty() || set.contains(s)){
                continue;
            }

            map.put(s, map.getOrDefault(s, 0) + 1);

            if(map.get(s) > maxFreq){
                maxFreq = map.get(s);
                ans = s;
            }
        }

        return ans;
    }
}