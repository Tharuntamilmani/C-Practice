class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> mp = new HashMap<>();
        int cs=0;
        mp.put(0,-1);
        for(int i=0;i<nums.length;i++){
            cs+=nums[i];
            int r = cs%k;
            if(mp.containsKey(r)){
                if(i-mp.get(r)>=2){
                    return true;
                }
            }
            else{
                mp.put(r,i);
            }
        }
        return false;
    }
}