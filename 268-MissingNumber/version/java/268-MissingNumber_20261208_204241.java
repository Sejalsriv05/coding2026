// Last updated: 08/12/2026, 20:42:41
1class Solution {
2    public int missingNumber(int[] nums) {
3        int n=nums.length;
4        int expectedsum=n*(n+1)/2;
5        int sum=0;
6        for(int i=0;i<=n-1;i++){
7            sum=sum+nums[i];
8        }
9        return expectedsum-sum;
10        
11    }
12}