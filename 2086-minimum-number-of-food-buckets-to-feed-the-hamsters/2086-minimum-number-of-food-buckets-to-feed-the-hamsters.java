class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        char[] hams = hamsters.toCharArray();

        for (int i = 0; i < n; i++) {
            if (hams[i] == 'H') {
                if (((i - 1) >= 0 && hams[i - 1] == 'B') || ((i + 1) < n) && (hams[i + 1] == 'B')) {
                    continue;
                }
                if ((i + 1) < n && hams[i + 1] == '.') {
                    hams[i + 1] = 'B';
                } else if ((i - 1) >= 0 && hams[i - 1] == '.') {
                    hams[i - 1] = 'B';
                } else {
                    return -1;
                }
            }
        }
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (hams[i] == 'B') {
                count++;
            }
        }
        return count;
    }
}