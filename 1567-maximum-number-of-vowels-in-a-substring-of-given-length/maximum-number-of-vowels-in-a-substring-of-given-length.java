class Solution {
    public int maxVowels(String s, int k) {
        int left = 0, right = s.length(), count = 0, maxVowels = 0;

        for(int i = left ; i < k ; i++){
            if(s.charAt(i) == 'a' || s.charAt(i) == 'e' || s.charAt(i) == 'i' || s.charAt(i) == 'o' || s.charAt(i) == 'u'){
                count += 1;
            }
        }
        maxVowels = count;
        for(int i = k ; i < right ; i++){
            if(s.charAt(i-k) == 'a' || s.charAt(i-k) == 'e' || s.charAt(i-k) == 'i' || s.charAt(i-k) == 'o' || s.charAt(i-k) == 'u'){
                count--;
            }
            if(s.charAt(i) == 'a' || s.charAt(i) == 'e' || s.charAt(i) == 'i' || s.charAt(i) == 'o' || s.charAt(i) == 'u'){
                count++;
            }
            maxVowels = Math.max(maxVowels , count);
        }
        return maxVowels;
    }
}