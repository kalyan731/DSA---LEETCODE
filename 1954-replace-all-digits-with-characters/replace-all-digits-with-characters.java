class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        String sb = "";
        for(int i = 0;i < n;i++){
            char ch = s.charAt(i);
            if(ch >= '0' && ch <= '9'){
                sb += (char)(ch - '0' + s.charAt(i-1));
            }else{
                sb += ch;

            }
        }
        return sb;
    }
}