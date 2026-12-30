// Last updated: 12/30/2026, 9:41:30 AM
1class Solution {
2    public int missingNumber(int[] nums) {
3        int n=nums.length;
4        int expect=(n*(n+1))/2;
5        int actual=0;
6        for(int i=0;i<nums.length;i++){
7            actual+=nums[i];
8        }
9        int value=expect-actual;
10        return value;
11    }
12}