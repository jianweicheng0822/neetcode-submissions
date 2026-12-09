class Solution {
    /*
    1 2 3 4 5 6
    6 1 2 3 4 5 
    5 6 1 2 3 4
    4 5 6 1 2 3
    右边都是 acceding order

    3 4 5 6 1 2
              
    nums[mid] < nums[r] 说明右边是acceding order 得看左边 
    
    
    */
    public int findMin(int[] nums) { 
        if(nums == null || nums.length ==0){
            return -1;//doesn't exist
        }
        int l =0;
        int r = nums.length -1;
        while(l < r){
            int m = l + (r - l)/2;
            if(nums[m] < nums[r]){
                r = m;
            }else{
                l = m+1;
            }
        }
        return nums[l];
        
    }
}
