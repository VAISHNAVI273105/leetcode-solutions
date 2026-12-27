class Solution {
    public void rotate(int[] nums, int z) {
        int n = nums.length;
        z = z % n;
        int[] arr = new int[n];
        int v = n - z;
        int k = 0;
        for(int i = v; i < n; i++) {
            arr[k] = nums[i];
            k++;
        }
        for(int i = 0; i < v; i++) {
            arr[k] = nums[i];
            k++;
        }
        for(int i = 0; i < n; i++) {
            nums[i] = arr[i];
        }
    }
}