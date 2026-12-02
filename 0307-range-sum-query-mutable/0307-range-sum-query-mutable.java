
class NumArray {

    int n;
    int[] tree;

    public NumArray(int[] nums) {
        n = nums.length;
        tree = new int[2 * n];

        for (int i = 0; i < n; i++) {
            tree[n + i] = nums[i];
        }

        for (int i = n - 1; i >= 1; i--) {
            tree[i] = tree[2 * i] + tree[2 * i + 1];
        }
    }

    public void update(int index, int val) {
        index += n;
        tree[index] = val;
        while (index > 1) {
            index /= 2;

            tree[index] =
                tree[2 * index] + tree[2 * index + 1];
        }
    }

    public int sumRange(int left, int right) {

        left += n;
        right += n;

        int sum = 0;

        while (left <= right) {

            if (left % 2 == 1) {
                sum += tree[left];
                left++;
            }

            if (right % 2 == 0) {
                sum += tree[right];
                right--;
            }

            left /= 2;
            right /= 2;
        }

        return sum;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna