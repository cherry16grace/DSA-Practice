class Solution {
    public int houseRobber(int[] money) {
        int len=money.length;
        if(len==1){
            return money[0];
        }
        int firstleft=solve(money,1,len-1);
        int lastleft=solve(money,0,len-2);

        int res=Math.max(firstleft,lastleft);
        return res;

    }
    public int solve(int[] money,int start,int end){
        int prev1=0;
        int prev2=0;
        for(int i=start;i<=end;i++){
            int take=money[i]+prev2;
            int skip=prev1;
            int curr=Math.max(take,skip);

            prev2=prev1;
            prev1=curr;
        }
        return prev1;
    }
}