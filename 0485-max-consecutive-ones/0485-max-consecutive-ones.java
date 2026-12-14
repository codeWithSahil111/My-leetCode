class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
       int currCount = 0;
       int count = 0;

       for(int n : nums){
        if(n == 1){
            currCount++;
        } else {
            currCount = 0;
        }
        count = Math.max(currCount,count);
       }
       return count;
    }
}