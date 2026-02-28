
class _169_majorityElement {
    public int majorityElement(int[] nums) {
        int candidate = -1;
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            if (count == 0) {
                candidate = nums[i];
            }
            if (nums[i] == candidate) {
                count++;
            } else {
                count--;
            }
        }
        return candidate;
    }
    
    public static void main(String[] args) {
        int[] arr = {2, 2, 1, 1, 1, 2, 2};
        _169_majorityElement sol = new _169_majorityElement();
        int res = sol.majorityElement(arr);
        System.out.println(res);
    }
}
