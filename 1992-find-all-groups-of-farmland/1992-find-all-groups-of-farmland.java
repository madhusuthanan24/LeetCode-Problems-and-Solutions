class Solution {
    public int[][] findFarmland(int[][] land) {
        int n=land.length;
        int m=land[0].length;
        List<int[]>ans=new ArrayList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(land[i][j]==1){
                    if((i==0||land[i-1][j]==0)&&(j==0||land[i][j-1]==0)){
                        int c1=i;
                        int c2=j;
                        while(c1+1<n&&land[c1+1][j]==1){
                            c1++;
                        }
                        while(c2+1<m&&land[i][c2+1]==1){
                            c2++;
                        }
                        ans.add(new int[]{i,j,c1,c2});
                    }
                }
            }
        }
        return ans.toArray(new int[ans.size()][4]);
    }
}