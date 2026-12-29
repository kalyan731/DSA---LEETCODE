class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        String sb = "";
        int max = Integer.MIN_VALUE;
        int count = 0;
        for(int i = 0;i < n;i++){
            char ch = s.charAt(i);
            if(sb.indexOf(ch) != -1){
                max = Math.max(max,count);
                sb = sb.substring(sb.indexOf(ch) + 1) + ch;
                count = sb.length();
            }else{
                sb += ch;
                count++;
            }

        }
        max = Math.max(max, count);
        return max;
    }
}