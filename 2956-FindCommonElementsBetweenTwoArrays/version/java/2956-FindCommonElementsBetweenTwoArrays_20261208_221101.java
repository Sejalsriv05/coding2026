// Last updated: 08/12/2026, 22:11:01
1class Solution {
2    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
3        HashSet<Integer> set1=new HashSet<>();
4        HashSet<Integer> set2=new HashSet<>();
5        for(int i:nums1){
6            set1.add(i);
7        }
8        for(int i:nums2){
9            set2.add(i);
10        }
11         int answer1 = 0;
12        int answer2 = 0;
13
14        for (int i : nums1) {
15            if (set2.contains(i)) {
16                answer1++;
17            }
18        }
19
20        for (int i : nums2) {
21            if (set1.contains(i)) {
22                answer2++;
23            }
24        }
25
26        return new int[]{answer1, answer2};
27    }
28}