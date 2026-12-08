class Solution {
    public int findMaxLength(int[] nums) {
        int n = nums.length;
        HashMap<Integer,Integer> mp = new HashMap<>();
        int sum=0;
        int sl=0;
        for(int i=0;i<n;i++){
            if(nums[i]==0){
                sum+=-1;
            }else{
                sum+=1;
            }
            if(sum==0){
                sl=i+1;
            }
            else if(mp.containsKey(sum)){
                sl=Math.max(sl,i-mp.get(sum));
            }
            else{
                mp.put(sum,i);
            }
        }
        return sl;
    }
}