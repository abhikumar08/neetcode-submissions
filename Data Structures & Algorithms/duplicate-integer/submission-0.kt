class Solution {
    fun hasDuplicate(nums: IntArray): Boolean {
        val setOfNums = mutableSetOf<Int>()
        for (num in nums){
            if (setOfNums.contains(num)){
                return true
            } else {
                setOfNums.add(num)
            }
        }
        return false
    }
}
