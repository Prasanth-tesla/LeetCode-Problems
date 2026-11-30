class Solution(object):
    def findDisappearedNumbers(self, nums):
        """
        :type nums: List[int]
        :rtype: List[int]
        """
        res, l = [], len(nums)

        for i in range(l):
            idx = abs(nums[i]) - 1
            nums[idx] = -abs(nums[idx])

        for i in range(l):
            if nums[i] > 0:
                res.append(i + 1)

        return res