class Solution {
    public boolean isAnagram(String s, String t) {

        int str1Length = s.length(); 
        int str2Length = t.length();
        int [] string = new int[ 27 ];

        if( str1Length != str2Length )
            return false ;

        for ( int i = 0 ; i < str1Length ; i++ ){
            string [s.charAt(i) - 'a']++ ;
        }

        for ( int i = 0 ; i < str1Length ; i ++ ){
            string [t.charAt(i) - 'a']-- ;
        }

        for ( int i = 0 ; i < 26 ; i ++){
            if(string[i] != 0 )
                return false ;
        }
        return true ;
    }
}

