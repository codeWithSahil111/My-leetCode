class Solution {
    public int longestConsecutive(int[] nums) {
         int count = 0;

        HashSet<Integer> set = new HashSet<>();

        for(int n : nums){
            set.add(n);
        }

        for(int n : set){
            if(set.contains(n - 1)) continue;

            int len = 1;

            while(set.contains(n + len)){
                len++;
            }

            count = Math.max(len, count);
        }

        return count;
    }
}