class Solution {
    public int minMoves(int[] nums) {

        int max = nums[0];
        int moves = 0;

        // Find the maximum number
        for (int num : nums) {
            if (num > max) {
                max = num;
            }
        }

        // Calculate total moves
        for (int num : nums) {
            moves += max - num;
        }

        return moves;
    }
        
}