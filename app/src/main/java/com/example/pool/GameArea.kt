package com.example.pool

import android.R
import android.graphics.Point
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.absoluteOffset
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlin.math.pow
import kotlin.math.roundToInt




//NEXT STEPS:

//1. SET UP BUTTONS TO LOCK IN POSITION OF CUE HEAD AND CUE TAIL
//2. SET UP DRAG GESTURES FOR PULL OF CUE
@Composable
fun GameArea(
    gameViewModel: GameViewModel = GameViewModel(),
    modifier: Modifier = Modifier
) {

    var gameState by remember {
        mutableStateOf(GameState())
    }

    var enabled by remember {
        mutableStateOf(true)
    }
    /*
    Text(
        text = "${gameState.cueHeadPosition.x}, ${gameState.cueHeadPosition.y}"
    )
    Text(
        text = "${gameState.cueTailPosition.x}, ${gameState.cueTailPosition.y}"
    )

    Text(
        text = enabled.toString()
    )
    */
    //The entire screen
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .fillMaxSize()
    ) {
        //The playing area
        Box(
            modifier = Modifier
                .fillMaxWidth(0.7f)
                .fillMaxHeight(0.6f)
                .border(width = 2.dp, color = Color.Black)
                .background(color = Color.Yellow)
        ) {
            //Test ball
            Box(
                modifier = Modifier
                    .absoluteOffset(x = (-10).dp, y = (-10).dp)
                    .offset {
                        IntOffset(
                            gameState.cueHeadPosition.x.roundToInt(),
                            gameState.cueHeadPosition.y.roundToInt()
                        )
                    }
                    .clip(shape = CircleShape)
                    .size(20.dp)
                    .background(color = Color.Red)
                    .pointerInput(Unit) {
                        detectDragGestures { _, dragAmount ->
                            if(
                                (gameState.cueHeadPosition.x + dragAmount.x - (gameState.cueTailPosition.x)).pow(2) +
                                (gameState.cueHeadPosition.y + dragAmount.y - (gameState.cueTailPosition.y)).pow(2)
                                < 600.toDouble().pow(2)
                            ) {
                                gameState = gameState.copy(
                                    cueHeadPosition = Offset(
                                        gameState.cueHeadPosition.x + dragAmount.x,
                                        gameState.cueHeadPosition.y + dragAmount.y
                                    )
                                )
                            }
                        }
                    }
            )

            //Test ball 2
            Box(
                modifier = Modifier
                    .absoluteOffset(x = (-10).dp, y = (-10).dp)
                    .offset {
                        IntOffset(
                            gameState.cueTailPosition.x.roundToInt(),
                            gameState.cueTailPosition.y.roundToInt()
                        )
                    }
                    .clip(shape = CircleShape)
                    .size(20.dp)
                    .background(color = Color.Blue)
                    .pointerInput(Unit) {
                        detectDragGestures { _, dragAmount ->
                            if(
                                (gameState.cueTailPosition.x + dragAmount.x - (gameState.cueHeadPosition.x)).pow(2) +
                                (gameState.cueTailPosition.y + dragAmount.y - (gameState.cueHeadPosition.y)).pow(2)
                                < 600.toDouble().pow(2)
                            ) {
                                gameState = gameState.copy(
                                    cueTailPosition = Offset(
                                        gameState.cueTailPosition.x + dragAmount.x,
                                        gameState.cueTailPosition.y + dragAmount.y
                                    )
                                )
                            }
                        }
                    }
            )

            Line(
                start = Point(gameState.cueTailPosition.x.toInt(), gameState.cueTailPosition.y.toInt()),
                end = Point(gameState.cueHeadPosition.x.toInt(), gameState.cueHeadPosition.y.toInt()),
                modifier = Modifier
                    //replace with pointer input and detect drag gestures
                    .clickable {
                        enabled = !enabled
                    },
                color = if(enabled) {
                    Color.Black
                } else {
                    Color.Red
                },
            )
        }
    }
}