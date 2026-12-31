class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement)) {
                return new int[] {map.get(complement), i};
            }
            map.put(nums[i], i);
        }
        return new int[] {};
    }
}

// t = O(n);
// s = O(n);

// nums = [3,4,5,6], target = 7
// i = 0; c = 4; m = [{3, 0}]
// i = 1; c = 3; m = [{3, 0}] r = [0, 1];



