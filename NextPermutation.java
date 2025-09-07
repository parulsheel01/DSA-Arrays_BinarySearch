class NextPermutation {
    public int[] nextPermutation(int[] nums) {
        int n = nums.length;
        int ind = -1;
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] < nums[i + 1]) {
                // int min=nums[i];
                ind = i;
                break;
            }
        }
        if (ind != -1) {
            for (int i = n - 1; i > ind; i--) {
                if (nums[i] > nums[ind]) {
                    // swap(nums[i+1],nums[ind]);
                    int temp1 = nums[i];
                    nums[i] = nums[ind];
                    nums[ind] = temp1;
                    break;
                }
            }
        }
        int start = ind + 1;
        int end = n - 1;

        while (start < end) {
            // Swap elements
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;

            // Move pointers
            start++;
            end--;
        }
        return nums;
    }
}