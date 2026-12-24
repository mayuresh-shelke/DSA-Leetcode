class Solution {
    public int lengthOfLongestSubstring(String s) {
        int j = 0, len = 0, maxlen =0;
        HashSet<Character> set = new HashSet<>();
        for( int i = 0 ; i < s.length() ; i++){
            
            if(!set.contains(s.charAt(i))){
                set.add(s.charAt(i));
                maxlen = Math.max(maxlen,i-j+1);
            }
            else{
                while(set.contains(s.charAt(i))){
                    set.remove(s.charAt(j));
                    j++;
                }
                set.add(s.charAt(i));
            }
        }
        return maxlen;
    }
}