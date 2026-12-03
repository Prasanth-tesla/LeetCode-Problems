class Solution {
public:
    vector<vector<int>> subsets(vector<int>& nums) {
        int n = nums.size();
        int tot = 1 << n;
        vector<vector<int>> subset;

        for(int i = 0; i < tot; i++) {
            vector<int> list;

            for(int j = 0; j < n; j++) {
                if((i & (1 << j)) != 0)
                    list.push_back(nums[j]);
            }

            subset.push_back(list);
        }

        return subset;
    }
};