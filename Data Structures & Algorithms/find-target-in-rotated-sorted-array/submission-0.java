class Solution {
     private int binarySearch(int nums[],int low , int high , int target){
        if(low>high){
            return -1;
        }
        int mid = low + (high-low)/2;
        if(nums[mid]==target){
            return mid;
        }
        if(nums[low]<=nums[mid]){
        if(nums[mid]>target && target>=nums[low]){
           return binarySearch(nums,low,mid-1,target);
        }
        return binarySearch(nums,mid+1,high,target);
        }
        else{
          if(nums[mid]<target && target<=nums[high]){
           return binarySearch(nums,mid+1,high,target);
        }
        return binarySearch(nums,low,mid-1,target);
        }  
        }
    
    public int search(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;
        return binarySearch(nums,low,high,target);
    }
}
