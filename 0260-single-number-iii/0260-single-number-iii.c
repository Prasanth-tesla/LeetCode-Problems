/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* singleNumber(int* nums, int numsSize, int* returnSize) {
    int* res = malloc(2 * sizeof(int));
    *returnSize = 2;

    int xor = 0;

    for(int i = 0; i < numsSize; i++) {
        xor ^= nums[i];
    }

    unsigned int mask = (unsigned int)xor & (-(unsigned int)xor);

    int a = 0, b = 0;

    for(int i = 0; i < numsSize; i++) {
        if((nums[i] & mask) != 0)
            a ^= nums[i];
        else
            b ^= nums[i];
    }

    res[0] = a;
    res[1] = b;

    return res;
}