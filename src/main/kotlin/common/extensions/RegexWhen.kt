package common.extensions

/**
 * A `when` over regex patterns whose branches can destructure the match groups.
 * Like `when`, the first matching branch wins; patterns are matched against the whole input.
 */
class RegexWhen<T>(private val input: String) {
    // Tracked separately from `result` so that a branch may legitimately return null
    private var matched = false
    private var result: T? = null

    infix fun String.then(branch: (MatchResult.Destructured) -> T) {
        if (matched) return
        toRegex().matchEntire(input)?.let {
            result = branch(it.destructured)
            matched = true
        }
    }

    @Suppress("UNCHECKED_CAST")
    fun result(): T = if (matched) result as T else error("'$input' matched no pattern")
}

fun <T> String.whenMatches(branches: RegexWhen<T>.() -> Unit): T =
    RegexWhen<T>(this).apply(branches).result()
