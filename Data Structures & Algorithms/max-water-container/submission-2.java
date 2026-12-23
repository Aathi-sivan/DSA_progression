class Solution {
    public int maxArea(int[] heights) {
        
        int right , left , area  , prevArea  ; 
        right = heights.length - 1 ; 
        left = 0 ;
        area = 0 ;

        while ( left < right ) { 

            prevArea = area ; 
            
            area = Math.min( heights [ left ] , heights [ right ] ) * ( right - left ) ; 

            area = Math.max ( area , prevArea ) ;



            if ( heights [ left ] < heights [ right ])
            {
                left ++ ;
                continue ; 
            }

            else if ( heights [ left ] > heights [ right ] ) 
            {
                right -- ;
                continue ;
            }

            else {
                left ++ ;
                continue ;
            }
            
        }
        return area ; 
    }
}
