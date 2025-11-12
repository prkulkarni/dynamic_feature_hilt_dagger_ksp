package com.example.feature_login

import com.example.myapp.FeatureDependencies
import dagger.Component

@Component(dependencies = [FeatureDependencies::class], modules = [FeatureModule::class])
interface FeatureComponent {
    fun inject(activity: LoginActivity)

    @Component.Builder
    interface Builder {
        fun dependencies(deps: FeatureDependencies): Builder
        fun build(): FeatureComponent
    }
}
