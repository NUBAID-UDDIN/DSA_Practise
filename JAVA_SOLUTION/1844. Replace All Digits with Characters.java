class Solution {
    public String replaceDigits(String s) {
        char[] chars = s.toCharArray();
        int n = chars.length;

        for (int i = 1; i < n; i++) {
            if (i % 2 != 0) {
                int temp = chars[i] - '0';
                chars[i] = (char) (chars[i - 1] + temp);
            }
        }

        return new String(chars);
    }
}
