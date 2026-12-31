class Solution {
    /*
    
    
    
    */
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        //Edge case
        int n = prerequisites.length;
    
        Map<Integer, List<Integer>> map   = new HashMap<>();
        int[]indegree = new int[numCourses];
        for(int i=0; i < numCourses; i++){
            map.put(i , new ArrayList<>());
        }
        for(int[] pre : prerequisites){
            int b = pre[1]; 
            int a = pre[0];
            map.get(b).add(a);
            indegree[a]++;// finish b before a     b->a
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i =0; i < numCourses; i++){
            if(indegree[i] == 0){
                q.offer(i);
            }
        }
        while(!q.isEmpty()){
            int size = q.size();
            for(int i =0; i < size; i++){
                int course = q.poll();
                       numCourses--;
                List<Integer> courses = map.get(course);
                for(int j : courses){
                    indegree[j]--;
                    if(indegree[j] ==0){
                        q.offer(j);
                       
                    }
                }
            }
        }
        return numCourses == 0;
    }
}
