class Solution {
    public int[][] findFarmland(int[][] land) {
        int n = land.length;
        int m = land[0].length;

        List<int[]> list = new ArrayList<>();
        for(int i = 0; i<n; i++){
            for(int j = 0; j<m; j++){
                if(land[i][j] == 1 && (i == 0 || land[i-1][j] == 0) && (j == 0 || land[i][j-1] == 0)){
                    int r = j;
                    int b = i;

                    while(r<m && land[i][r] == 1){
                        r++;
                    }

                    while(b<n && land[b][j] == 1){
                        b++;
                    }

                    list.add(new int[]{i,j,b-1,r-1});

                }
            }
        }

        return list.toArray(new int[0][]);

    }
}