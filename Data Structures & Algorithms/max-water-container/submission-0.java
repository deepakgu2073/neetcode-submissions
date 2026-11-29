class Solution {
    public int maxArea(int[] heights) {

        int vol = 0,max = 0, current = 0, min = 0;
        int left = 0, right = heights.length-1; 
        while(left<right){
            min = Math.min(heights[left],heights[right]);
            vol = (right-left) * min;
            max = Math.max(max,vol);
            while(left<heights.length && heights[left]<=min) left++;
            while(right>=0 && heights[right]<=min) right--;
        }
        return max;
        
    }
}
