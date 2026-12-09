class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length-1;
        while(left<right){
            int x = target-numbers[left];
            if(x==numbers[right]){
                return new int[]{left + 1, right + 1};
            }
            if(x<numbers[right]){
                right--;
            }
            if(x>numbers[right]){
                left++;
            }
        }
        return new int[]{};
    }
}
