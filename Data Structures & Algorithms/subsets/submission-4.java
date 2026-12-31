class Solution {
    /*
    []
[1] 2 3  [2] 3 [3]
1 2 
    
    */
    private List<List<Integer>> output = new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        if(nums == null || nums.length ==0 ){
            return new ArrayList<>();
        }
        backtrack(nums, new ArrayList<>(), 0);
        return output;
    }
    private void backtrack(int[]nums, List<Integer> path, int startIndex){
        //We collect every result 
        output.add(new ArrayList<>(path));
        for(int i = startIndex; i < nums.length; i++){
            path.add(nums[i]);
            backtrack(nums,path,i+1);
            path.remove(path.size()-1);
        }

    }
}
