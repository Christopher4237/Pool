package com.example.pool

import androidx.compose.runtime.snapshots.SnapshotMutableState
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class GameViewModel: ViewModel() {
    private val _state =
        MutableStateFlow(GameState())

    val state: StateFlow<GameState> = _state.asStateFlow()

    /*
    fun updateCueHeadPositionX(
        x: SnapshotMutableState<Float>
    ) {
        _state.update {
            it.copy(
                cueHeadPositionX = x
            )
        }
    }

    fun updateCueHeadPositionY(
        y: Float
    ) {
        _state.update {
            it.copy(
                cueHeadPositionY = y
            )
        }
    }

     */
}