public class MaxValueWithoutAdj{
    static int maxVal(int[] nums){
        if(nums.length==1) return nums[0];
        if(nums.length==2) Math.max(nums[0], nums[1]);
        int[] dp = new int[nums.length];
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);
        for(int i=2; i<nums.length; i++){
            dp[i] = Math.max( nums[i] + dp[i-2], dp[i-1]);
        }
        return dp[nums.length-1];
    }
    public static void main(String[] args){
        int[] nums = {1, 6, 2, 7, 2, 0};
        int ans = maxVal(nums);
        System.out.println(ans);
    }
}