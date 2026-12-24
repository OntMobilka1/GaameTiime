package com.example.gaametiime

import kotlinx.serialization.Serializable

@Serializable
object Splash

@Serializable
object SignUp

@Serializable
object SignIn

@Serializable
object Landing

@Serializable
object Discover

@Serializable
data class CombatInfo(val gameId: Long)

@Serializable
data class CircleGame(val gameId: Long)