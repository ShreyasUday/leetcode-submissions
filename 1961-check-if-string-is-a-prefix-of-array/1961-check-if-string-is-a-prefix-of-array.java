class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length;
        StringBuilder str = new StringBuilder();
        for(int i = 0; i<n; i++){
            str.append(words[i]);
            if(s.equals(str.toString())) return true;
        }
        return false;
    }
}