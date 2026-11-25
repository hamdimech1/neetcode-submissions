class Solution {
    public int[] productExceptSelf(int[] nums) {
          int[] re=new int[nums.length];
        List<Integer>prefix=new ArrayList<>();
        List<Integer>postfix=new ArrayList<>(Collections.nCopies(nums.length-1, 0));

        prefix.add(0, nums[0]);
        postfix.add(nums.length-1,nums[nums.length-1] );
        System.out.println(nums.length);

        for (int i=1;i<=nums.length-1;i++){
            Integer s;
            s= prefix.get(i-1)*nums[i];
            prefix.add(i,s);



        }
        for (int i= nums.length-2;i>=0;i--){
            Integer p;
            p= postfix.get(i+1)*nums[i];
            postfix.set(i,p);
        }
        for (int i=0;i<= nums.length-1;i++){
            if (i==0){
                re[0]= postfix.get(i+1);

            }
            else if (i== nums.length-1){
                re[i]=prefix.get(i-1);
            }
            else {
                re[i]=prefix.get(i-1)*postfix.get(i+1);
            }

        }
        
        return  re;
    }
    }
  
