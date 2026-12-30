// Last updated: 12/30/2026, 9:44:34 AM
1import java.util.HashSet;
2
3class Solution {
4    public int missingNumber(int[] nums) {
5
6        HashSet<Integer> set = new HashSet<>();
7
8        for (int num : nums) {
9            set.add(num);
10        }
11
12        for (int i = 0; i <= nums.length; i++) {
13            if (!set.contains(i)) {
14                return i;
15            }
16        }
17
18        return -1;
19    }
20}