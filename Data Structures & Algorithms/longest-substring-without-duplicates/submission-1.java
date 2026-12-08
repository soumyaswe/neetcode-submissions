class Solution {
    public int lengthOfLongestSubstring(String s) {
        boolean vis[] = new boolean[128];
        int l = 0, r = 0;
        int len = 0;

        while(r < s.length()) {
            if(!vis[s.charAt(r)]) {
                vis[s.charAt(r)] = true;
                len = Math.max(len, r - l + 1);
                r++;
            } else {
                vis[s.charAt(l)] = false;
                l++;
            }
        }

        return len;
    }
}
