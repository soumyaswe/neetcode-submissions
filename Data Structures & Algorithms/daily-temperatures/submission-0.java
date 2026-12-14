class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int result[] = new int[temperatures.length];
        int stack[] = new int[temperatures.length];
        int top = -1;

        for(int i=0; i<temperatures.length; i++) {
            while(top > -1 && temperatures[stack[top]] < temperatures[i]) {
                int idx = stack[top--];
                result[idx] = i - idx;
            }
            stack[++top] = i;
        }

        return result;
    }
}
