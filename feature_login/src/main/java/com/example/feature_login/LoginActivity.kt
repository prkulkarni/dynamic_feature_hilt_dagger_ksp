package com.example.feature_login

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.myapp.FeatureDependencies
import dagger.hilt.android.EntryPointAccessors
import javax.inject.Inject

class LoginActivity : AppCompatActivity() {

    @Inject lateinit var loginHelper: LoginHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val deps = EntryPointAccessors.fromApplication(
            applicationContext,
            FeatureDependencies::class.java
        )

        val component = DaggerFeatureComponent.builder()
            .dependencies(deps)
            .build()

        component.inject(this)

        Toast.makeText(this, loginHelper.login("Prasad"), Toast.LENGTH_SHORT).show()
    }
}
