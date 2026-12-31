// Last updated: 12/31/2026, 3:11:11 PM
1class Solution {
2    public int trap(int[] height) {
3        int left = 0;
4        int right = height.length - 1;
5        int leftMax = 0;
6        int rightMax = 0;
7        int water = 0;
8        while (left < right) {
9            if (height[left] < height[right]) {
10                if (height[left] >= leftMax) {
11                    leftMax = height[left];
12                } else {
13                    water += leftMax - height[left];
14                }
15                left++;
16            } else {
17                if (height[right] >= rightMax) {
18                    rightMax = height[right];
19                } else {
20                    water += rightMax - height[right];
21                }
22                right--;
23            }
24        }
25        return water;
26    }
27}