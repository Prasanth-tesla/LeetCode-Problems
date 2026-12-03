class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        int n = nums.length;
        int tot = 1 << n;

        List<List<Integer>> subsets = new ArrayList<>();

        for(int i = 0; i < tot; i++) {
            List<Integer> list = new ArrayList<>();

            for(int j = 0; j < n; j++) {
                if((i & (1 << j)) != 0) {
                    list.add(nums[j]);
                }
            }

            subsets.add(list);
        }

        return subsets;
    }
}