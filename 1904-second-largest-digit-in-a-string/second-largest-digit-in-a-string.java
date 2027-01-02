class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int max1 = -1;
        for(int i = 0;i < s.length();i++){
            char c = s.charAt(i);
            if(Character.isDigit(c)){
                int num = c - '0';
                if(num > max){
                    max1 = max;
                    max = num;
                    
                }else if(num > max1 && num < max){
                    max1 = num;
                }
            }
        }
        return max1;
    }
}