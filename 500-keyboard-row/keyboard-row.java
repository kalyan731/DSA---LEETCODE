class Solution {
    public String[] findWords(String[] words) {
        String r1 = "qwertyuiop";
        String r2 = "asdfghjkl";
        String r3 = "zxcvbnm";
        ArrayList<String> arr = new ArrayList<>();

        for(int i = 0; i < words.length;i++){
            String w1 =  words[i].toLowerCase();
            if(fits(w1,r1) || fits(w1,r2) || fits(w1,r3)){
                arr.add(words[i]);
            }
        }
        return arr.toArray(new String[0]);
        
    }
    private boolean fits(String word, String row) {
        for (char c : word.toCharArray()) {
            if (row.indexOf(c) == -1) {
                return false;
            }
        }
        return true;
    }
}