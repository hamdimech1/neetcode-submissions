class Solution {
    public int characterReplacement(String s, int k) {
           Map <Character,Integer> count =new HashMap<>();
       int maxfreq=0;
       int best=0;
       int left=0;
       for (int right =0 ;right <=s.length()-1;right++) {
           char c = s.charAt(right);
           count.put(c, count.getOrDefault(c,0)+1);
           maxfreq=Math.max(maxfreq,count.get(c));
           while ((right-left+1)-maxfreq>k){
               char leftward =s.charAt(left);
               count.put(leftward,count.get(leftward)-1);
               left++;
           }
           best=Math.max(best,right-left+1);

       }

        return best;
    }
}
