// Last updated: 12/30/2026, 11:59:36 AM
1class Solution {
2    public int[] twoSum(int[] numbers, int target) {
3        int left=0;
4        int right=numbers.length-1;
5        while(left<right){
6            int digit=numbers[left]+numbers[right];
7            if(digit==target){
8                return new int[]{left+1,right+1};
9            }
10            else if(digit<target){
11                left+=1;
12            }
13            else{
14                right-=1;
15            }
16        }
17        return new int[]{};
18    }
19}