class Solution {
    public int maxProduct(int[] nums) {
          int bestend = nums[0];
        int worstend = nums[0];
        int maxProd= nums[0];
        for(int i=1;i<nums.length;i++){
            int tempBest = bestend;

            bestend = Math.max(nums[i], Math.max(nums[i] * tempBest, nums[i] * worstend));
            worstend = Math.min(nums[i], Math.min(nums[i] * tempBest, nums[i] * worstend));
            if(bestend>maxProd){
                maxProd=bestend;
            }
        }
        return maxProd;
    }
}