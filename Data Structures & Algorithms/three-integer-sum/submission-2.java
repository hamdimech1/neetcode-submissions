class Solution {
     public List<List<Integer>> threeSum(int[] nums) {
       List<List<Integer>>sol=new ArrayList<>();

        Arrays.sort(nums);
        for (int n:nums){
            System.out.print(n+",");
        }
        System.out.println();
        for (int i=0;i<= nums.length-2;i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            Integer left =i+1;Integer right= nums.length-1;
        while(left<right){
            int sum=nums[i]+nums[left]+nums[right];
            if (sum==0){
                sol.add(List.of(nums[i],nums[left],nums[right]));
                left++;
                right--;

                while (left < right && nums[left] == nums[left - 1]) {
                    left++;
                }

                while (left < right && nums[right] == nums[right + 1]) {
                    right--;
                }
            } else if (sum<0) {
                left++;

            }
            else {right--;}
        }
        }


        return sol;
    }
}
