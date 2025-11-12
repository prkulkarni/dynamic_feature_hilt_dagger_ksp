package com.example.myapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.play.core.splitinstall.SplitInstallManagerFactory
import com.google.android.play.core.splitinstall.SplitInstallRequest

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1️⃣ Create SplitInstallManager
        val splitInstallManager = SplitInstallManagerFactory.create(this)

        // 2️⃣ Build request for the dynamic feature module
        val request = SplitInstallRequest.newBuilder()
            .addModule("feature_login") // module name as in settings.gradle
            .build()

        // 3️⃣ Start install
        splitInstallManager.startInstall(request)
            .addOnSuccessListener {
                // 4️⃣ Launch the dynamic feature activity after installation
                val intent = Intent().setClassName(
                    packageName,
                    "com.example.feature_login.LoginActivity"
                )
                startActivity(intent)
            }
            .addOnFailureListener { exception ->
                Toast.makeText(
                    this,
                    "Failed to install module: ${exception.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
    }
}
