class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        
        int[] pre = new int[n+1];
        int[] post = new int[n+1];

        Arrays.fill(pre,m+1);
        Arrays.fill(post,-1);

        pre[0] = 0;
        for(int i = 0, j = 0; i<n && j<m; j++){
            if(s.charAt(i) == t.charAt(j)){
                pre[++i] = j+1;
            }
        }

        post[n] = m;
        for(int i = n-1, j = m-1; i>=0 && j>=0; j--){
            if(s.charAt(i) == t.charAt(j)){
                post[i--] = j;
            }
        }

        for(int i = 0; i<n; i++){
            if(pre[i] < post[i+1]) return true;
        }

        return false;
    }
}