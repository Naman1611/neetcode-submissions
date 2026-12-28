class User{
    List<int[]> tweets;
    Set<Integer> follows;
    int userId;
    User(int userId){
        tweets = new ArrayList<>();
        follows = new HashSet<>();
        this.userId = userId;
    }
}
class Twitter {

    HashMap<Integer, User> map;
    int tc = 0;
    public Twitter() {
        map = new HashMap<>();
    }
    
    public void postTweet(int userId, int tweetId) {
        tc++;
        if(!map.containsKey(userId)){
            User user = new User(userId);
            map.put(userId, user);
        }
        map.get(userId).tweets.add(new int[]{tweetId, tc});
    }
    
    public List<Integer> getNewsFeed(int userId) {
        if(!map.containsKey(userId)) return new ArrayList<>();

        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> b[1] - a[1]);
        User user = map.get(userId);
        for(int x : user.follows){
            List<int[]> tweets = map.get(x).tweets;
            int k = 0;

            for (int i = tweets.size() - 1; i >= 0 && k < 10; i--) {
                pq.offer(tweets.get(i));
                k++;
            }
        }
        List<int[]> tweets = user.tweets;
        int k = 0;

        for (int i = tweets.size() - 1; i >= 0 && k < 10; i--) {
            pq.offer(tweets.get(i));
            k++;
        }

        List<Integer> res = new ArrayList<>();
        
        k = 10;
        while(!pq.isEmpty() && k > 0){
            res.add(pq.poll()[0]);
            k--;
        }
        return res;

    }
    
    public void follow(int followerId, int followeeId) {
        if(!map.containsKey(followerId)){
            User user = new User(followerId);
            map.put(followerId, user);
        }
        if(!map.containsKey(followeeId)){
            User user = new User(followeeId);
            map.put(followeeId, user);
        }

        map.get(followerId).follows.add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        if(!map.containsKey(followerId) || !map.containsKey(followeeId)){
            return;
        }
        map.get(followerId).follows.remove(followeeId);
    }
}
