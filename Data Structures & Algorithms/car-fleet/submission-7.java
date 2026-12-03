class Solution {
    /**
        pos
        speed

      4 1  0 7

      
        x x x x x x x x x x x x x x x 
        0        
          1     
                 4 


        x x x x x x x x x x x x x x x 

    car fleet: A car reach up other cars


   table:

   pos   speed  time
   0       1    10   prev  = 10 > 4.5
   1       2    4.5  curTime =  4.5
   4       2    3    curTime = 3, 
   7       2   1.5
    target  - cur pos   / speed = hr 
    if we compare hours, if its less or equal that means we reach up 


    target=10
position=[0,4,2]
speed=[2,1,3]

 0    2   5
 4    1   6  cur =6  > prev = 2
 2    3   2.  cur  =2   >  prev 0
    **/
        
        public int carFleet(int target, int[] position, int[] speed) {
            if(target == 0 || position.length ==0 || speed.length ==0){
            return 0;
        }
        int count =0;
        Map<Integer, Integer> m = new HashMap<>();
        for(int i =0; i < position.length;i++){
            m.put(position[i], speed[i]);
        }

        Arrays.sort(position);
       double prev = 0;
        for(int i =position.length - 1; i >=0; i--){
            double curtime  = (double)(target - position[i]) / m.get(position[i]);
            if(curtime > prev ){
                prev = curtime;
                count++;
            }
        }
        return count;
    }
}
    
