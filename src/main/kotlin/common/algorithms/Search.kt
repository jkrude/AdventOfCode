package common.algorithms

import java.util.*

data class Stepped<T>(val value: T, val step: Int)

/**
 * @property visited every node visited at least once, in visit order (BFS: by distance from the start, DFS: in DFS order).
 * @property target the first visited node matching the `stopAt` predicate, or null if the search was exhaustive.
 */
data class SearchResult<V>(val visited: Set<V>, val target: V?)

object Search {

    class SearchBuilder<V>(private val starts: Iterable<V>) {

        private lateinit var baseNeighbors: (V) -> Iterable<V>
        private val neighborTransforms = mutableListOf<(V, Iterable<V>) -> Iterable<V>>()
        private val neighborsOf: (V) -> Iterable<V>
            get() {
                return { v -> neighborTransforms.fold(this.baseNeighbors(v)) { ns, t -> t(v, ns) } }
            }

        private lateinit var target: (V) -> Boolean
        private var visitor: (V) -> Unit = {}
        private var revisitNodes: Boolean = false

        fun neighbors(supplier: (V) -> Iterable<V>): SearchBuilder<V> {
            this.baseNeighbors = supplier
            return this
        }

        fun neighbors(map: Map<V, Iterable<V>>): SearchBuilder<V> {
            this.baseNeighbors = { map[it] ?: emptyList() }
            return this
        }

        fun stopAt(predicate: (V) -> Boolean): SearchBuilder<V> {
            this.target = predicate
            return this
        }

        fun onEachVisit(consumer: (V) -> Unit): SearchBuilder<V> {
            this.visitor = consumer
            return this
        }

        fun allowRevisit(): SearchBuilder<V> {
            revisitNodes = true
            return this
        }

        fun withSteps(initialStep: Int = 0): SearchBuilder<Stepped<V>> {
            // `step` is part of the equals check so Stepped(v,0) and Stepped(v,1) is not a revisit
            val builder = SearchBuilder(
                this.starts.map { Stepped(it, initialStep) }
            )

            if (this::target.isInitialized) {
                builder.stopAt { this.target(it.value) }
            }
            builder.onEachVisit { (v, _) -> this.visitor(v) }
            if (this::baseNeighbors.isInitialized) {
                builder.neighbors { (v, step) ->
                    this.neighborsOf(v).map { Stepped(it, (step + 1)) }
                }
            }
            if (this.revisitNodes) builder.allowRevisit()
            return builder
        }

        fun mapNeighbors(transform: (node: V, neighbors: Iterable<V>) -> Iterable<V>): SearchBuilder<V> {
            neighborTransforms += transform
            return this
        }

        fun executeDfs() = start(Deque<V>::addFirst)

        fun executeBfs() = start(Deque<V>::addLast)

        fun dFSWithTrace(): List<V>? {
            require(this::target.isInitialized, { "In order to build a trace a target predicate is required." })
            val parents: MutableMap<V, V?> = mutableMapOf()
            starts.forEach { parents[it] = null }
            val neighbors = neighborsOf
            // Only the first discovery may set a parent; later ones could point back into the subtree and form a cycle
            val addWithNeighbor: (V) -> Iterable<V> = {
                neighbors(it).onEach { n -> if (n !in parents) parents[n] = it }
            }
            val target = genericSearch(
                this.starts,
                neighbours = addWithNeighbor,
                add = Deque<V>::addFirst,
                isTarget = target,
                callOnEachVisited = visitor
            ).target ?: return null
            return reconstruct(target, parents)

        }

        private fun start(addTo: Deque<V>.(V) -> Unit): SearchResult<V> {
            if (!this::target.isInitialized) {
                target = { false }
            }
            return genericSearch(
                this.starts,
                neighbours = neighborsOf,
                add = addTo,
                isTarget = target,
                callOnEachVisited = visitor,
                revisitNodes = revisitNodes
            )
        }
    }

    fun <V> startingFrom(start: V) =
        SearchBuilder(listOf(start))

    fun <V> startingFrom(startVertices: Iterable<V>): SearchBuilder<V> =
        SearchBuilder(startVertices)


    private fun <Vertex> genericSearch(
        start: Iterable<Vertex>,
        neighbours: (Vertex) -> Iterable<Vertex>,
        add: (Deque<Vertex>, Vertex) -> Unit,
        isTarget: (node: Vertex) -> Boolean = { _ -> false },
        callOnEachVisited: (Vertex) -> Unit = {},
        revisitNodes: Boolean = false
    ): SearchResult<Vertex> {
        val visited = mutableSetOf<Vertex>()
        val queue: Deque<Vertex> = ArrayDeque()

        start.forEach { queue.push(it) }
        while (queue.isNotEmpty()) {
            val currentNode = queue.removeFirst()
            if (!revisitNodes && visited.contains(currentNode)) {
                continue
            }
            visited.add(currentNode)

            callOnEachVisited(currentNode)

            if (isTarget(currentNode)) return SearchResult(visited, currentNode)

            neighbours(currentNode).forEach { node ->
                add(queue, node)
            }
        }
        return SearchResult(visited, null)
    }

    private fun <T> reconstruct(last: T, parents: Map<T, T?>): MutableList<T> {
        val path = mutableListOf<T>()
        var curr: T? = last
        while (curr != null) {
            path.add(curr)
            curr = parents[curr]
        }
        path.reverse()
        return path
    }

    fun <V> SearchBuilder<Stepped<V>>.maxSteps(n: Int) =
        mapNeighbors { (_, step), ns -> if (step >= n) emptyList() else ns }


}