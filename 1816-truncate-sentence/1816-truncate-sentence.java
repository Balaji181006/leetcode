class Solution {
    public String truncateSentence(String s, int k) {
        String z = "";
        int cnt = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ' ') {
                cnt++;
                if (cnt == k) {
                    break;
                }
            }
            z = z + s.charAt(i);
        }
        return z;
    }
}