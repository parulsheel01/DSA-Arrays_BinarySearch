public class CntInversion {
    
    public static int mergeSort(int[] arr, int left, int right){
        int cnt=0;
        if(left>=right) return cnt;
        if (left < right) {
            int mid = left + (right - left) / 2;

            // Sort left half
            cnt+=mergeSort(arr, left, mid);

            // Sort right half
            cnt+=mergeSort(arr, mid + 1, right);

            // Merge both halves
            cnt+=merge(arr, left, mid, right);
        }
        return cnt;
    }

    // Merge two sorted subarrays: arr[left...mid] and arr[mid+1...right]
    public static int merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        // Create temp arrays
        int[] L = new int[n1];
        int[] R = new int[n2];

        // Copy data
        for (int i = 0; i < n1; i++)
            L[i] = arr[left + i];
        for (int j = 0; j < n2; j++)
            R[j] = arr[mid + 1 + j];

        // Merge temp arrays back into arr[left...right]
        int i = 0, j = 0, k = left;
        int cnt=0;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
                cnt += (n1 - i);
            }
        }

        // Copy remaining elements
        while (i < n1) {
            arr[k++] = L[i++];
        }

        while (j < n2) {
            arr[k++] = R[j++];
        }
        return cnt;
    }
    public static int cntInversion(int[] nums){
        int n=nums.length;
        int cnt=0;
        mergeSort(nums, 0,n-1);
        return cnt;
    }
}
