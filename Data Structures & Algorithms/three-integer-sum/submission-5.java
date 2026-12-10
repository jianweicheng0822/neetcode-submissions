class Solution {
    /*
     nums = [-1,0,1,2,-1,-4]
              -4 -1 -1 -1 0 1 1 2 2
                  i
                          l  r


               
    
    
    */
    public List<List<Integer>> threeSum(int[] nums) {
        if(nums == null || nums.length ==0){
            return new ArrayList<>();
        }
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        for(int i =0; i < nums.length; i++){
            int l = i+1;
            int r = nums.length-1;
            if(i > 0 && nums[i] == nums[i-1]){
                continue;
            }
            while(l < r){
                int sum = nums[i] + nums[l] + nums[r];
                if(sum == 0){
                    res.add(Arrays.asList(nums[i], nums[l], nums[r]));
                    l++;
                    r--;
                    while(l < r && nums[l] == nums[l-1]){
                        l++;
                    }
                }else if (sum > 0){
                    r--;
                }else{
                    l++;
                }
                
            }        
    }
    return res;
}
}
