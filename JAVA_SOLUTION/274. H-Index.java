class Solution {
    public int hIndex(int[] citations) {
        int n = citations.length;
        int[] counts = new int[n + 1];

        for (int c : citations) {
            if (c >= n) {
                counts[n]++;
            } else {
                counts[c]++;
            }
        }

        int papers = 0;
        for (int h = n; h >= 0; h--) {
            papers += counts[h];
            if (papers >= h) {
                return h;
            }
        }

        return 0;
    }
}
