class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left =0;
    int max=0;
   Map<Character ,Integer>lastseen=new HashMap<>();
   for (int right =0;right<s.length();right++){
       char c=s.charAt(right);
       if(lastseen.containsKey(c)&&lastseen.get(c)>=left){
           left=lastseen.get(c)+1;
       }
       lastseen.put(c,right);
       max=Math.max(max,right-left+1);
   }

    return max;
    } 
}
