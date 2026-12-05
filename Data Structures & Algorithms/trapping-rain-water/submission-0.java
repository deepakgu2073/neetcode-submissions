class Solution {
    public int trap(int[] height) {
        int[] prefix = new int[height.length];
        int[] suffix = new int[height.length];
        int max = Integer.MIN_VALUE;
        for(int i = 0; i<height.length; i++){
            if(height[i]>max) max = height[i];
            prefix[i] = max;
        }
        max = Integer.MIN_VALUE;
        for(int i = height.length-1; i>=0; i--){
            if(height[i]>max) max = height[i];
            suffix[i] = max;
        }
        int sum = 0;
        for(int i = 1; i<height.length-1; i++){
            int diff = Math.min(prefix[i], suffix[i]) - height[i];
            if(diff > 0) sum += diff;
        }
        return sum;
    }
}
