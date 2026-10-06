class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>>ans=new ArrayList<>();
        for(int i=0;i<numRows;i++){
            List<Integer>row=new ArrayList<>();
            for(int j=0;j<=i;j++){
                if(j==0 ||j==i)//first ele && last ele==1
                row.add(1);
                else
                row.add(ans.get(i-1).get(j-1)+ans.get(i-1).get(j));//dp ele=aboveleft+above right
            }
            ans.add(row);
        }
        return ans;
    }
}