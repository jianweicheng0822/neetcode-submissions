/*
Design a X

X

Features:
post tweets
follow/unfollow each other
view 10 most recent tweets

Users id should be unique, they can post tweets, each tweet has each own id and 

1 10
2 20
20 10 
*/
class Twitter {
    static class Tweet{
        int id;
        int timestamp;
        Tweet(int id, int timestamp){
            this.id = id;
            this.timestamp = timestamp;
        }
    }
    private Map<Integer, List<Tweet>> userToTweets;
    private Map<Integer, Set<Integer>> follows;
    //need pq to rangew
    private int time =0;
    public Twitter() {
        userToTweets = new HashMap<>();
        follows = new HashMap<>();
    }
    
    public void postTweet(int userId, int tweetId) {
        Tweet t = new Tweet(tweetId, time);
        time++;
        if(!userToTweets.containsKey(userId)){
            userToTweets.put(userId, new ArrayList<>());
        }
        userToTweets.get(userId).add(t);
    }
    
   public List<Integer> getNewsFeed(int userId) {
    PriorityQueue<Tweet> pq = new PriorityQueue<>((a, b) -> b.timestamp - a.timestamp);

    // 1. 自己的推文
    if (userToTweets.containsKey(userId)) {
        for (Tweet t : userToTweets.get(userId)) {
            pq.offer(t);
        }
    }

    // 2. 关注的人的推文
    if (follows.containsKey(userId)) {
        for (int followeeId : follows.get(userId)) {
            if (userToTweets.containsKey(followeeId)) {    // 他可能没发过
                for (Tweet t : userToTweets.get(followeeId)) {
                    pq.offer(t);
                }
            }
        }
    }

    // 3. 取最新的 10 条
    List<Integer> result = new ArrayList<>();
    while (!pq.isEmpty() && result.size() < 10) {
        Tweet t = pq.poll();
        result.add(t.id);
    }
    return result;
}
    
    public void follow(int followerId, int followeeId) {
        //Edge case: follow myself
        if(followerId == followeeId){
            return;
        }
        if(!follows.containsKey(followerId)){
            follows.put(followerId, new HashSet<>());
        }
        follows.get(followerId).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
         //Edge case: unfollow myself
        if(followerId == followeeId){
            return;
        }
         if(!follows.containsKey(followerId)){
            follows.put(followerId, new HashSet<>());
        }
        follows.get(followerId).remove(followeeId);
    }
}
