
class Solution {
    fun groupAnagrams(strs: Array<String>): List<List<String>> =
        strs
            .map { Pair(encodeString(it), it) }
            .groupBy({ it.first }, { it.second })
            .values
            .toList()

    private fun encodeString(s: String): String {
        val counts = s.groupingBy { it }.eachCount()
        return ('a'..'z').joinToString("") { "$it${counts[it] ?: 0}" }
    }
}