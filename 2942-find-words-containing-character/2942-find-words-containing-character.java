class Solution {
    public static boolean stringCheck(String s,char x){
        for(char c : s.toCharArray()){
            if(c == x){
                return true;
            }
        }
        return false;
    }
    public List<Integer> findWordsContaining(String[] words, char x) {
        List<Integer> ans = new ArrayList<>();

        for(int i =0; i<words.length; i++){
            if(stringCheck(words[i],x)){
                ans.add(i);
            }
        }   
        return ans;
    }
}