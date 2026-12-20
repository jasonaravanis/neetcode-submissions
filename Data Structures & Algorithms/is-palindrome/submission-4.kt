
class Solution {
    fun isPalindrome(s: String): Boolean {
        var i = 0
        var j = s.length - 1

        if (s.length < 2) {
            return true
        }

        while (j > i) {
            if (!s[i].isLetterOrDigit()) {
                i += 1
                continue
            }
            if (!s[j].isLetterOrDigit()) {
                j -= 1
                continue
            }
            if (s[i].uppercaseChar() != s[j].uppercaseChar()) {
                return false
            }
            i += 1
            j -= 1
        }
        return true
    }
}
