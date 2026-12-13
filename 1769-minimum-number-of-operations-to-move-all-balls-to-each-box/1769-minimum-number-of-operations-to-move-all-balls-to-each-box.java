class Solution {
    public int[] minOperations(String boxes) {

        int[] ans = new int[boxes.length()];

        for (int currentBox = 0; currentBox < boxes.length(); currentBox++) {
            if (boxes.charAt(currentBox) == '1') {
                for (int newPosition = 0; newPosition < boxes.length(); newPosition++) {
                    ans[newPosition] += Math.abs(newPosition - currentBox);
                }
            }
        }

        return ans;
        
    }
}