class Solution {
    public int countKDifference(int[] nums, int k) {

        // int ans = 0;

        // for (int i = 0; i < nums.length; i++) {
        //     for (int j = 0; j < nums.length; j++) {
        //         if (i < j && Math.abs(nums[i] - nums[j]) == k) {
        //             ans++;
        //         }
        //     }
        // }

        // return ans;

        // optimal solution
        int ans = 0;
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int n : nums){
            ans += map.getOrDefault(n - k, 0) + map.getOrDefault(n + k, 0);
            map.put(n, map.getOrDefault(n , 0) + 1);
        }
        return ans;

        
    }
}