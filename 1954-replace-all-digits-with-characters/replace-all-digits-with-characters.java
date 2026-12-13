class Solution {
    public String replaceDigits(String s) {
        
        char[] sb = s.toCharArray();
        for(int i = 1;i < sb.length;i +=2){
            int shift = sb[i] - '0';
            sb[i]  = (char)(sb[i-1] + shift);
        }
        return new String(sb);
    }
}