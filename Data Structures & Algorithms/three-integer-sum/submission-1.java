class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> resultSet = new HashSet<>();
        
        // Sort the array first so triplets are naturally ordered (helps avoid duplicates)
        Arrays.sort(nums);
        int n = nums.length;

        for (int i = 0; i < n - 2; i++) {
            // Skip duplicate values for the first element to optimize speed
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            // Standard 2Sum HashSet to store elements seen so far in this inner loop
            Set<Integer> seen = new HashSet<>();
            
            for (int j = i + 1; j < n; j++) {
                int complement = -nums[i] - nums[j];
                
                if (seen.contains(complement)) {
                    // Since nums is sorted, [nums[i], complement, nums[j]] is always in ascending order
                    resultSet.add(Arrays.asList(nums[i], complement, nums[j]));
                }
                
                seen.add(nums[j]);
            }
        }

        return new ArrayList<>(resultSet);
    }
}
