class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder(s);
        for (int i = 0; i < sb.length() - 1; i++) {
            char ca = sb.charAt(i);          // sb
            char ca1 = sb.charAt(i + 1);     // sb
            if ((ca - 'a' + 1) % 26 == ca1 - 'a' || (ca1 - 'a' + 1) % 26 == ca - 'a') {
                sb.delete(i, i + 2);
                i = Math.max(i - 2, -1);
            }
        }
        return sb.toString();
        
    }
}