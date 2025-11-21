package com.grd.simplerestapi.data.mvi

import kotlinx.coroutines.flow.*

interface Intent
interface State

abstract class Store<I : Intent, S : State>(initial: S) {
    private val _state = MutableStateFlow(initial)
    val state: StateFlow<S> = _state

    protected fun setState(reducer: S.() -> S) {
        _state.value = _state.value.reducer()
    }

    abstract fun onIntent(intent: I)
}
