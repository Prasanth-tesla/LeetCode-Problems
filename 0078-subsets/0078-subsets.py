class Solution(object):
    def subsets(self, nums):
        """
        :type nums: List[int]
        :rtype: List[List[int]]
        """
        n = len(nums)
        tot = 1 << n

        subsets = []
        for i in range(tot):
            li = []

            for j in range(n):
                if (i & (1 << j)) != 0:
                    li.append(nums[j])

            subsets.append(li)
        
        return subsets
