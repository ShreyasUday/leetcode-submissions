class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] map = new boolean[128][128];

        int n = s.length();

        for (int i = 0; i < mappings.length; i++) {
            map[mappings[i][0]][mappings[i][1]] = true;
        }

        for (int i = 0; i <= n - sub.length(); i++) {

            boolean temp = false;
            for (int j = 0; j < sub.length(); j++) {
                if (s.charAt(i + j) == sub.charAt(j) || map[sub.charAt(j)][s.charAt(i + j)]) {
                    temp = true;
                } else {
                    temp = false;
                    break;
                }
            }
            if (temp == false)
                continue;
            else
                return true;
        }
        return false;
    }
}