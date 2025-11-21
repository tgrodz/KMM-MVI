package com.grd.simplerestapi.data.mvi


import com.grd.simplerestapi.data.ApiClient
import com.grd.simplerestapi.data.model.Post
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

sealed class PostIntent : Intent {
    object Load : PostIntent()
    data class Select(val id: Int) : PostIntent()
}

data class PostState(
    val posts: List<Post> = emptyList(),
    val loading: Boolean = false,
    val error: String? = null,
    val selected: Post? = null
) : State

class PostStore : Store<PostIntent, PostState>(PostState()) {
    private val scope = CoroutineScope(Dispatchers.Main)
    override fun onIntent(intent: PostIntent) = when (intent) {
        PostIntent.Load -> load()
        is PostIntent.Select -> select(intent.id)
    }
    private fun load() {
        setState { copy(loading = true, error = null) }
        scope.launch {
            try {
                val list = ApiClient.fetchPosts()
                setState { copy(posts = list, loading = false) }
            } catch (e: Throwable) {
                setState { copy(error = e.message, loading = false) }
            }
        }
    }
    private fun select(id: Int) {
        val p = state.value.posts.find { it.id == id }
        setState { copy(selected = p) }
    }
}