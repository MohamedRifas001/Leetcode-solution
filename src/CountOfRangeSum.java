class CountofRangeSum {
    public int countRangeSum(int[] nums, int lower, int upper) {
        int n = nums.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
        return countAndMerge(prefix, 0, n, lower, upper);
    }
    private int countAndMerge(long[] prefix, int left, int right, int lower, int upper) {
        if (left >= right) {
            return 0;
        }
        int mid = left + (right - left) / 2;
        int count = countAndMerge(prefix, left, mid, lower, upper)
                + countAndMerge(prefix, mid + 1, right, lower, upper);
        int start = mid + 1;
        int end = mid + 1;
        for (int i = left; i <= mid; i++) {
            while (start <= right && prefix[start] - prefix[i] < lower) {
                start++;
            }
            while (end <= right && prefix[end] - prefix[i] <= upper) {
                end++;
            }
            count += end - start;
        }
        merge(prefix, left, mid, right);
        return count;
    }
    private void merge(long[] prefix, int left, int mid, int right) {
        long[] temp = new long[right - left + 1];
        int i = left;
        int j = mid + 1;
        int k = 0;
        while (i <= mid && j <= right) {
            if (prefix[i] <= prefix[j]) {
                temp[k++] = prefix[i++];
            } else {
                temp[k++] = prefix[j++];
            }
        }
        while (i <= mid) {
            temp[k++] = prefix[i++];
        }
        while (j <= right) {
            temp[k++] = prefix[j++];
        }
        System.arraycopy(temp, 0, prefix, left, temp.length);
    }
}