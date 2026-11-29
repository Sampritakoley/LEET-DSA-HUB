class Solution {

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int m = nums1.length;
        int n = nums2.length;

        int low = 0;
        int high = m;

        int half = (m + n + 1) / 2;

        while (low <= high) {

            int partitionA = low + (high - low) / 2;

            int partitionB = half - partitionA;

            int leftA = (partitionA == 0)
                    ? Integer.MIN_VALUE
                    : nums1[partitionA - 1];

            int rightA = (partitionA == m)
                    ? Integer.MAX_VALUE
                    : nums1[partitionA];

            int leftB = (partitionB == 0)
                    ? Integer.MIN_VALUE
                    : nums2[partitionB - 1];

            int rightB = (partitionB == n)
                    ? Integer.MAX_VALUE
                    : nums2[partitionB];

            if (leftA > rightB) {

                high = partitionA - 1;

            }
            else if (leftB > rightA) {

                low = partitionA + 1;

            }
            else {

                int leftMax = Math.max(leftA, leftB);
                if ((m + n) % 2 == 1) {
                    return leftMax;
                }

                int rightMin = Math.min(rightA, rightB);
                return (leftMax + rightMin) / 2.0;
            }
        }

        return 0.0;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna