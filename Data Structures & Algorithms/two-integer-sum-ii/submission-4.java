class Solution {
    /*

    1 2 3 4 target 3

    binary serach
    */
    public int[] twoSum(int[] numbers, int target) {
        if (numbers == null || numbers.length == 0) {
            return new int[] {};
        }
        int l = 0;
        int r = numbers.length - 1;
        while (l < numbers.length) {
            int ans = numbers[l] + numbers[r];
            if (ans == target) {
                return new int[] {l+1, r+1};
            } else {
                if (ans < target) {
                    l++;
                } else {
                    r--;
                }
            }
        }
        return new int[] {};
    }
}
