/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* findDisappearedNumbers(int* nums, int numsSize, int* returnSize) {
    int* disArr = malloc(numsSize * sizeof(int));
    int id = 0;

    for(int i = 0; i < numsSize; i++) {
        int idx = (nums[i] > 0) ? nums[i] - 1 : -nums[i] - 1;
        nums[idx] = (nums[idx] > 0) ? -nums[idx] : nums[idx];
    }

    for(int i = 0; i < numsSize; i++) {
        if(nums[i] > 0) {
            disArr[id++] = i + 1; 
        }
    }

    *returnSize = id;

    return disArr;
}