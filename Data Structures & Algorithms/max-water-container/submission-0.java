class Solution {
    public int maxArea(int[] heights) {
        
        int right = heights.length-1 , maxArea = 0;
        int left = 0 , height , width , area;

        while( left < right )
        {
            height = Math.min(heights[left],heights[right]);
            width = right - left ;
            area = height * width ; 

            if( heights[right] < heights[left] )
                right--;
            else 
                left++;
            maxArea = Math.max(area , maxArea);

        }
        return maxArea;
    }
}
