class Solution(object):
    def trap(self, height):
        """
        :type height: List[int]
        :rtype: int
        """
        left, right = 0, len(height) - 1

        leftMax = rightMax = rain = 0

        while left < right:
            if height[left] < height[right]:
                if height[left] < leftMax:
                    rain += leftMax - height[left]
                else:
                    leftMax = height[left]
                left += 1
            else:
                if height[right] < rightMax:
                    rain += rightMax - height[right]
                else:
                    rightMax = height[right]
                right -= 1
        
        return rain