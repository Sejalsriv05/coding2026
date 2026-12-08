// Last updated: 08/12/2026, 20:56:14
1class Solution {
2    public int findDuplicate(int[] nums) {
3        HashSet<Integer> set=new HashSet<>();
4        for(int i=0;i<nums.length;i++){
5            if(set.contains(nums[i])){
6                return nums[i];
7            }
8            else{
9                set.add(nums[i]);
10            }
11        }
12        return -1;
13    
14    }
15}