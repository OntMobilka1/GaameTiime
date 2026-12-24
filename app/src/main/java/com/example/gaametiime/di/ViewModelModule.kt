package com.example.gaametiime.di

import com.example.gaametiime.presentation.circlegame.CircleVM
import com.example.gaametiime.presentation.combatinfo.CombatInfoVM
import com.example.gaametiime.presentation.discover.DiscoverVM
import com.example.gaametiime.presentation.landing.LandingVM
import com.example.gaametiime.presentation.signin.SignInVM
import com.example.gaametiime.presentation.signup.SignUpVM
import com.example.gaametiime.presentation.splash.SplashVM
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val ViewModelModule = module {
    viewModelOf(::SplashVM)
    viewModelOf(::SignUpVM)
    viewModelOf(::SignInVM)
    viewModelOf(::LandingVM)
    viewModelOf(::DiscoverVM)
    viewModelOf(::CombatInfoVM)
    viewModelOf(::CircleVM)
}