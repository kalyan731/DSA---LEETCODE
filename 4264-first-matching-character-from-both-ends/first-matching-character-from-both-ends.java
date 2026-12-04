class Solution {
    public int firstMatchingIndex(String s) {
        int i = 0;
        int j = s.length()-1;
        int min = Integer.MAX_VALUE;
        while(i <= j){
            if(s.charAt(i) == s.charAt(j)){
                min = Math.min(min,i);
            }
            i++;
            j--;

        }
        return min == Integer.MAX_VALUE ? -1 : min;
        
    }
}