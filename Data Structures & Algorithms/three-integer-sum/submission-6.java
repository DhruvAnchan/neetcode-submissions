class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        int count = 0;
        for (int i = 0; i < nums.length-2; i++) {
            if(i > 0 && nums[i] == nums[i-1]){
                continue;
            }else if(nums[i]>0){
                break;
            }
            // System.out.println("Loop count: "+count++);
            int l = i+1;
            int r = nums.length-1;
            
            while(l<r){
                int sum = nums[i]+nums[l]+nums[r];
                // System.out.println("Sum = "+sum);
                if(sum > 0){
                    r--;
                }else if(sum<0){
                    l++;
                }else if(sum == 0){
                    // System.out.printf("Selected: %d, %d, %d",nums[i],nums[l],nums[r]);
                    List<Integer> temp = new ArrayList<>();
                    temp.add(nums[i]);
                    temp.add(nums[l]);
                    temp.add(nums[r]);
                    result.add(temp);
                    l++;r--;
                    while(l<r && nums[l]==nums[l-1]) l++;
                    while(l<r && nums[r]==nums[r+1]) r--;
                }
            }
        }
        return result;
    }
}
