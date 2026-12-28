class Solution {

    public int countRangeSum(int[] nums, int lower, int upper) {

        long[] prefix = new long[nums.length + 1];

        for (int i = 0; i < nums.length; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        return mergeSort(prefix, 0, prefix.length - 1, lower, upper);
    }

    private int mergeSort(long[] sum, int low, int high,
                          int lower, int upper) {

        if (low >= high) return 0;

        int mid = low + (high - low) / 2;

        int count = mergeSort(sum, low, mid, lower, upper)
                  + mergeSort(sum, mid + 1, high, lower, upper);

        int j = mid + 1;
        int k = mid + 1;

        for (int i = low; i <= mid; i++) {

            while (j <= high && sum[j] - sum[i] < lower) {
                j++;
            }

            while (k <= high && sum[k] - sum[i] <= upper) {
                k++;
            }

            count += k - j;
        }

        long[] temp = new long[high - low + 1];

        int i = low;
        j = mid + 1;
        int idx = 0;

        while (i <= mid && j <= high) {
            if (sum[i] <= sum[j]) {
                temp[idx++] = sum[i++];
            } else {
                temp[idx++] = sum[j++];
            }
        }

        while (i <= mid) {
            temp[idx++] = sum[i++];
        }

        while (j <= high) {
            temp[idx++] = sum[j++];
        }

        for (int x = 0; x < temp.length; x++) {
            sum[low + x] = temp[x];
        }

        return count;
    }
}