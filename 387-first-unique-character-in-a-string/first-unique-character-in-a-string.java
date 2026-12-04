class Solution {
    public int firstUniqChar(String t) {
        HashMap<Character,Integer> mp = new HashMap<>();
        for(char a: t.toCharArray()){
            mp.put(a,mp.getOrDefault(a,0)+1);
        }
        for(int i=0;i<t.length();i++){
            if(mp.get(t.charAt(i))==1){
                return i;
            }
        }
        return -1;
    }
}