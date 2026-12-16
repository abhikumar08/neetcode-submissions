class Solution {
    fun groupAnagrams(strs: Array<String>): List<List<String>> {
        val groups = mutableMapOf<String, ArrayList<String>>()
        strs.forEach { str ->
            val sortedList = str.toCharArray().sorted()
            val sortedString = sortedList.toCharArray().concatToString()
            if(!groups.contains(sortedString)){
                groups[sortedString] = ArrayList()
            }
            if (sortedString == str.toCharArray().sorted().toCharArray().concatToString()){
                groups[sortedString]?.add(str)
            }
        }

        val list = mutableListOf<List<String>>()
        groups.forEach { (_, strings) ->
            list.add(strings)
        }
        return list
    }
}
