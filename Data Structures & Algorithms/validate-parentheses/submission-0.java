class Solution {
public boolean isValid(String s) {
        Set<Character> se=new HashSet<>();
        Map<Character,Character>mp=new HashMap<>();
        Stack<Character> stack=new Stack<>();
        se.add('[');se.add('(');se.add('{');
        mp.put(')','(');
        mp.put('}','{');
        mp.put(']','[');
        for (Character ch:s.toCharArray()){
            if (se.contains(ch)){
                stack.push(ch);
            }

            else {
                if (stack.empty()){
                    return false;
                }
                Character out =stack.pop();
                if (!(mp.get(ch)==out) ){
                    return false;
                }
            }
        }

        return stack.empty();
    }
}
