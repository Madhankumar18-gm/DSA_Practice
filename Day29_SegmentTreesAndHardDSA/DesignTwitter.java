package Day29_SegmentTreesAndHardDSA;

import java.util.*;

public class DesignTwitter {

    private static int globalTime = 0;

    private static class Tweet {
        final int id;
        final int time;
        Tweet next;
        Tweet(int id, int time) { this.id = id; this.time = time; }
    }

    private final Map<Integer, Tweet> userHead = new HashMap<>();
    private final Map<Integer, Set<Integer>> following = new HashMap<>();

    public void postTweet(int userId, int tweetId) {
        Tweet t = new Tweet(tweetId, ++globalTime);
        t.next = userHead.get(userId);
        userHead.put(userId, t);
    }

    public void follow(int followerId, int followeeId) {
        if (followerId != followeeId) {
            following.computeIfAbsent(followerId, k -> new HashSet<>()).add(followeeId);
        }
    }

    public void unfollow(int followerId, int followeeId) {
        Set<Integer> set = following.get(followerId);
        if (set != null) set.remove(followeeId);
    }

    public static void main(String[] args) {
        DesignTwitter tw = new DesignTwitter();
        tw.postTweet(1, 5);
        assert Collections.singletonList(5).equals(tw.getNewsFeed(1)) : "Own tweet failed";
    }
}
