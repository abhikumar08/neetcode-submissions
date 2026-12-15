class Solution {
    fun twoSum(nums: IntArray, target: Int): IntArray {
        val indices = mutableMapOf<Int, Int>()
        for (index in nums.indices){
            val num: Int = nums[index]
            indices[num] = index;
        }
        for (index in nums.indices){
            val num: Int = nums[index]
            val otherNum = target -num;
            if (indices[otherNum]!=null && index !=indices[otherNum]){
                return intArrayOf(index, indices[otherNum]!!);
            }
        }
        return intArrayOf()
    }
}
