class Solution {
    public int longestConsecutive(int[] nums) {
        int longest = 0;
        HashSet<Integer> set = new HashSet<>();
        for(int n : nums) {
            set.add(n);
        }

        int len;
        for(int n : nums) {
            if(!set.contains(n - 1)) {
                len = 1;
                while(set.contains(n + len)) {
                    len += 1; 
                }
                
                longest = Math.max(len, longest);
            }
        }

        return longest;
    }
}
