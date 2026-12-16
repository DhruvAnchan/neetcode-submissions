class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Map<Set<Integer>,Integer> memo = new HashMap<>();
        Arrays.sort(nums);
        for (int i = 0; i < nums.length; i++) {
            int l = i+1;
            int r = nums.length-1;
            while(l<r){
                int sum = nums[i]+nums[l]+nums[r];
                //System.out.println("Sum = "+sum);
                List<Integer> temp = new ArrayList<>();
                if(sum > 0){
                    r--;
                }else if(sum<0){
                    l++;
                }else if(sum == 0){
                    //System.out.printf("Selected: %d, %d, %d",nums[i],nums[l],nums[r]);
                    temp.add(nums[i]);
                    temp.add(nums[l]);
                    temp.add(nums[r]);
                    Set<Integer> tempSet = new HashSet<>();
                    tempSet.addAll(temp);
                    if(!memo.containsKey(tempSet)){
                        memo.put(tempSet,null);
                        result.add(temp);
                    }
                    l++;
                }
            }
        }
        return result;
    }
}
