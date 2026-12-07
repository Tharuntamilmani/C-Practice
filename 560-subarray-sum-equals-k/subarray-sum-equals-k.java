class Solution {
    public int subarraySum(int[] num, int k) {
        int n = num.length;
        int c=0;
        for(int i=0;i<n;i++){
            int sum = 0;
            sum+=num[i];
            if(sum==k){
                c++;
            }
            for(int j=i+1;j<n;j++){
                sum+=num[j];
                if(sum==k){
                    c++;
                }
            }
        }
        return c;
    }
}