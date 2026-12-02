//min heap - O(n log k)
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int n : nums) {
            map.put(n, map.getOrDefault(n, 0) + 1);
        }

        PriorityQueue<int []> minHeap = new PriorityQueue<>((a, b) -> a[1] - b[1]);

        for(int key : map.keySet()) {
            minHeap.offer(new int[] {key, map.get(key)});
            if(minHeap.size() > k) {
                minHeap.poll();
            }
        }

        int res[] = new int[k];
        int idx = 0;
        while(!minHeap.isEmpty()) {
            res[idx++] = minHeap.poll()[0];
        }

        return res;
    }
}
