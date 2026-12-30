class Solution {
    public String freqAlphabets(String s) {
        StringBuilder a = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            int x = 0;
            if (i + 2 >= s.length()) {
                x = s.charAt(i) - 48;
            } else if (s.charAt(i + 2) == '#') {
                x = s.charAt(i) - 48;
                x = x * 10;
                i++;
                x = x + s.charAt(i) - 48;
                i++;
            } else {
                x = s.charAt(i) - 48;
            }
            char z = (char) (x + 96);
            a.append(z);
        }
        return a.toString();
    }
}