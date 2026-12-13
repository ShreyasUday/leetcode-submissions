class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        char[] arr = s.toCharArray();
        for (int i = 0; i < n; i = i + 2) {
            if ((i + 1) < n) {
                char temp = shift(arr[i], arr[i + 1] - '0');
                arr[i + 1] = temp;
            }
        }

        StringBuilder str = new StringBuilder();
        for(int i = 0; i<n; i++){
            str.append(arr[i]);
        }
        return str.toString();
    }

    public char shift(char c, int pos) {
        char temp = (char) (c + pos);
        return temp;

    }
}