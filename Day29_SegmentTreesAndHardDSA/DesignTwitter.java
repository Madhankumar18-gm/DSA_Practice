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

    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<Tweet> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b.time, a.time));
        if (userHead.containsKey(userId)) maxHeap.offer(userHead.get(userId));
        for (int followee : following.getOrDefault(userId, Collections.emptySet())) {
            Tweet head = userHead.get(followee);
            if (head != null) maxHeap.offer(head);
        }
        List<Integer> feed = new ArrayList<>();
        while (!maxHeap.isEmpty() && feed.size() < 10) {
            Tweet top = maxHeap.poll();
            feed.add(top.id);
            if (top.next != null) maxHeap.offer(top.next);
        }
        return feed;
    }

    public static void main(String[] args) {
        DesignTwitter tw = new DesignTwitter();
        tw.postTweet(1, 5);
        assert Collections.singletonList(5).equals(tw.getNewsFeed(1)) : "Own tweet failed";
        tw.follow(1, 2);
        tw.postTweet(2, 6);
        assert Arrays.asList(6, 5).equals(tw.getNewsFeed(1)) : "Followed feed failed";
        tw.unfollow(1, 2);
        assert Collections.singletonList(5).equals(tw.getNewsFeed(1)) : "Unfollow feed failed";
        assert tw.getNewsFeed(999).isEmpty() : "Empty user feed";
    }
}
