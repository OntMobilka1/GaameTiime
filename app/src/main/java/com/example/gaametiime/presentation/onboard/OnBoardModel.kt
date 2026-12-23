package com.example.gaametiime.presentation.onboard

import com.example.gaametiime.R

data class OnBoardModel(
    val title: String,
    val description: String,
    val imgRes: Int
)

val OnBoardItems = listOf(
    OnBoardModel(
        title = "Get Paid! Playing Video Game",
        description = "Earn points and real cash when you win a battle with no delay in cashing out",
        imgRes = R.drawable.onboard0
    ),
    OnBoardModel(
        title = "Schedule Games With Friends ",
        description = "Easily create an upcoming event and get ready for battle. Yeah! real combat fella.",
        imgRes = R.drawable.onboard1
    ),
    OnBoardModel(
        title = "Text, Audio and Video Chat",
        description = "Intuitive real life experience on mobile. Chat with fellow gamers before and after combat for free!",
        imgRes = R.drawable.onboard2
    )
)