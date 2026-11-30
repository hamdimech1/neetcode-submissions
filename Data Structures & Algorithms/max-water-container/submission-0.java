class Solution {
 public int maxArea(int[] heights) {
        int max=0;
        Integer left=0;Integer right = heights.length-1;

        while (left <right ){
           Integer width=right -left;
           Integer height=Math.min(heights[right],heights[left] );
           Integer s=height*width;
           if (s>max){
               max=s;
           }

           if (heights[left]>heights[right]){
               right --;
           }
           else {left++;}
        }

        return max;
    }
}
