class _01_rotatedArray {
    public static void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n;

        int step = 0;
        while (step < k) {
            int last = nums[n - 1];

            for (int i = n - 1; i > 0; i--) {
                nums[i] = nums[i - 1];
            }

            nums[0] = last; // Fix: Place the last element at the front
            step++; // Fix: Increment step to avoid infinite loop
        }
    }

    public static void main(String args[]) {
        int arr[] = {10, 20, 30, 40, 50};

        System.out.println("Before rotation:");
        for (int num : arr) {
            System.out.print(num + " ");
        }

        rotate(arr, 3);

        System.out.println("\nAfter rotation:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
