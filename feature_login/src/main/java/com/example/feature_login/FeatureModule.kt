package com.example.feature_login

import com.example.myapp.UserRepository
import dagger.Module
import dagger.Provides

@Module
object FeatureModule {
    @Provides
    fun provideLoginHelper(repo: UserRepository): LoginHelper = LoginHelper(repo)
}
