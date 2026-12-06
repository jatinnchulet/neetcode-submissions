class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        Set<Integer> set = new HashSet<>();
        int maxCount = 1;

        if(nums.length==0)return 0;

        for(int num:nums){
            set.add(num);
        }
        for(int j:set){
            if(!set.contains(j-1)){
                int counter = 1;
                int x = j;
                while(set.contains(x+1)){
                    x++;
                    counter++;
                }
             maxCount=Math.max(counter,maxCount);   
            }
        }
        return maxCount;
    }
}
