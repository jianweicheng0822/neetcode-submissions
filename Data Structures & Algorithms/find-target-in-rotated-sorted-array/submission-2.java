class Solution {
    /*
    

    Check which half is sorted, then determine the target
 5 1 2 3 4 
     m   r
     nums[r] < target && target <= nums[r]
   target  = 4 
    */
    public int search(int[] nums, int target) {
        if(nums == null || nums.length ==0){
            return -1;
        }
        int l =0;
        int r = nums.length -1;
        //We still need l == r 
        while(l <= r){
            int m = l + ( r -l)/2;
            if(nums[m] == target){
                return m;
            }
            //Left half is sorted
            if(nums[l] <= nums[m]){
                if(nums[l] <= target && target < nums[m]){
                     r = m -1;
                }else{
                     l = m +1;
                }
            }else{
                if(nums[m] < target && target <= nums[r]){
                    l = m+1;
                }else{
                    r = m-1;
                }
            }
        }
        return -1;
    }
}
