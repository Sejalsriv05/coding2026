// Last updated: 03/12/2026, 17:21:41
1class Solution {
2    public List<Integer> findDuplicates(int[] nums) {
3        ArrayList<Integer>duplicate=new ArrayList<>();
4        HashSet<Integer>set=new HashSet<>();
5        int a=0;
6        for(int i=0;i<nums.length;i++){
7            if(set.contains(nums[i])){
8                duplicate.add(nums[i]);
9                
10
11                }
12                else{
13                    set.add(nums[i]);
14                }
15            }
16           
17        
18        return duplicate;
19        
20    }
21}