class Solution {
    public int[] findThePrefixCommonArray(int[] A, int[] B) {

        // brute force
        int n = A.length;
        int[] prefixCommonArray = new int[n];

        // loop through each index to calculate common elements for each prefix
        for (int currentIndex = 0; currentIndex < n; ++currentIndex) {
            int commonCount = 0;

            // compare the elements in A and B within the range of current predix
            for (int aIndex = 0; aIndex <= currentIndex; ++aIndex) {
                for (int bIndex = 0; bIndex <= currentIndex; ++bIndex) {
                    // check if elements match and count if they do
                    if (A[aIndex] == B[bIndex]) {
                        ++commonCount;
                        break; // prevent counting duplicates
                    }
                }
            }

            // store the count of common elements for the current prefix
            prefixCommonArray[currentIndex] = commonCount;
        }

        // return the final array with counts of common elements in each prefix
        return prefixCommonArray;
        
    }
}