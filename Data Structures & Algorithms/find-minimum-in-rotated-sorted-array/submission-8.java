class Solution {
    /*
    1 2 3 4 5 
    5 1 2 3 4
    4 5 1 2 3
    3 4 5 1 2
    
    */
    public int findMin(int[] nums) {
        if(nums == null || nums.length ==0){
            return 0;
        }
        int l = 0;
        int r = nums.length -1;
        while(l < r){
            int m = l + (r - l) /2;
            if(nums[m] < nums[r]){
                r = m;
            }else{
                l = m+1;
            }
        }
        return nums[l];
    }
}
