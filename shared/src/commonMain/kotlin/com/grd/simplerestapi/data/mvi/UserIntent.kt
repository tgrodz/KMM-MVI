package com.grd.simplerestapi.data.mvi

import com.grd.simplerestapi.data.ApiClient
import com.grd.simplerestapi.data.model.User
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

sealed class UserIntent : Intent {
    object Load : UserIntent()
    data class Select(val id: Int) : UserIntent()
}

data class UserState(
    val users: List<User> = emptyList(),
    val loading: Boolean = false,
    val error: String? = null,
    val selected: User? = null
) : State

class UserStore : Store<UserIntent, UserState>(UserState()) {
    private val scope = CoroutineScope(Dispatchers.Main)
    override fun onIntent(intent: UserIntent) = when (intent) {
        UserIntent.Load -> load()
        is UserIntent.Select -> select(intent.id)
    }
    private fun load() {
        setState { copy(loading = true, error = null) }
        scope.launch {
            try {
                val list = ApiClient.fetchUsers()
                setState { copy(users = list, loading = false) }
            } catch (e: Throwable) {
                setState { copy(error = e.message, loading = false) }
            }
        }
    }
    private fun select(id: Int) {
        val u = state.value.users.find { it.id == id }
        setState { copy(selected = u) }
    }
}