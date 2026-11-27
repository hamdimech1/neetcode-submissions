class Solution {
   public int longestConsecutive(int[] nums) {
        Set<Integer>s=new HashSet<>();
     for (int n:nums){
         s.add(n);
     }
     Integer best=0;
     for (int k:s){
        if (!s.contains(k-1)){
            int current=k;
            int len=1;
            while ((s.contains(current+1))){
            current++;
            len++;
            }
            best=Math.max(best,len);
        }
     }
        return best;
    }}

