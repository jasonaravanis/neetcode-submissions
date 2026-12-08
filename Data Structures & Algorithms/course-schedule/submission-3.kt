class Solution {
    fun canFinish(
        numCourses: Int,
        prerequisites: Array<IntArray>,
    ): Boolean {
        if (numCourses == 0) return true
        val coursePresMap = HashMap<Int, MutableSet<Int>>()
        val safeArray = BooleanArray(numCourses)
        val pathStack = ArrayDeque<Int>()

        for (numCourse in 0 until numCourses) {
            coursePresMap[numCourse] = mutableSetOf()
        }

        prerequisites.forEach {
            val course = it[0]
            val prerequisite = it[1]
            val coursePres = coursePresMap[course]
            coursePres?.add(prerequisite)
        }

        return (0 until numCourses).all { dfs(it, coursePresMap, pathStack, safeArray) }
    }

    private fun dfs(
        node: Int,
        coursePresMap: HashMap<Int, MutableSet<Int>>,
        pathStack: ArrayDeque<Int>,
        safeArray: BooleanArray,
    ): Boolean {
        if (safeArray[node]) return true
        if (pathStack.contains(node)) return false
        pathStack.addLast(node)
        val pres = coursePresMap[node] ?: throw Exception("missing preqs array")
        pres.forEach {
            val result = dfs(it, coursePresMap, pathStack, safeArray)
            if (!result) return false
        }
        safeArray[node] = true
        pathStack.removeLast()
        return true
    }
}
