package com.example.pool

import androidx.compose.ui.geometry.Offset

data class GameState (
    //val Balls = MutableList<Ball> = mutableListOf(),
    val cueHeadPosition: Offset = Offset(500f, 500f),
    val cueTailPosition: Offset = Offset(200f, 500f)

)