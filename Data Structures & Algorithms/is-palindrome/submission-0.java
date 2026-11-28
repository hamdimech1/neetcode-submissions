class Solution {
    public boolean isPalindrome(String s) {
          String nospace=s.replaceAll("[^a-zA-Z0-9]","").toLowerCase(Locale.ROOT);
        System.out.println(nospace);
        Integer left=0;Integer right=nospace.length()-1;
        char[] ch=nospace.toCharArray();
        while (left<right){
            if (ch[left]==ch[right]){
                left++;
                right--;
            }
            else {
            return false;}
        }

        return true;
    }
}
