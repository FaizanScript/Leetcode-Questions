class Solution {
    public int[] findThePrefixCommonArray(int[] A, int[] B) {

        // brute force
        // int n = A.length;
        // int[] prefixCommonArray = new int[n];

        // // loop through each index to calculate common elements for each prefix
        // for (int currentIndex = 0; currentIndex < n; ++currentIndex) {
        //     int commonCount = 0;

        //     // compare the elements in A and B within the range of current predix
        //     for (int aIndex = 0; aIndex <= currentIndex; ++aIndex) {
        //         for (int bIndex = 0; bIndex <= currentIndex; ++bIndex) {
        //             // check if elements match and count if they do
        //             if (A[aIndex] == B[bIndex]) {
        //                 ++commonCount;
        //                 break; // prevent counting duplicates
        //             }
        //         }
        //     }

        //     // store the count of common elements for the current prefix
        //     prefixCommonArray[currentIndex] = commonCount;
        // }

        // // return the final array with counts of common elements in each prefix
        // return prefixCommonArray;


        // better
        int n = A.length;
        int[] prefixCommonArray = new int[n];

        // Initialize sets to store elements from A and B
        Set<Integer> elementsInA = new HashSet<Integer>();
        Set<Integer> elementsInB = new HashSet<Integer>();

        // Iterate through the elements of both arrays
        for (int currentIndex = 0; currentIndex < n; ++currentIndex) {
            // Add current elements from A and B to respective sets
            elementsInA.add(A[currentIndex]);
            elementsInB.add(B[currentIndex]);

            int commonCount = 0;

            // Count common elements between the sets
            for (int element : elementsInA) {
                if (elementsInB.contains(element)) {
                    ++commonCount;
                }
            }

            // Store the count of common elements for the current prefix
            prefixCommonArray[currentIndex] = commonCount;
        }

        // Return the final array with counts of common elements in each prefix
        return prefixCommonArray;
    }
}