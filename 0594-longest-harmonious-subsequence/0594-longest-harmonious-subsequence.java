class Solution {
    public int findLHS(int[] nums) {
        Arrays.sort(nums);
        int m = 0;
        int i = 0,j = 0;
        while(j < nums.length){
            int dif = nums[j] - nums[i];
            if(dif == 1){
                m = Math.max(m , j - i + 1);
                j++;
            }else if(dif < 1){
                j++;
            }else{
                i++;
            }
        }
        return m;
    }
}