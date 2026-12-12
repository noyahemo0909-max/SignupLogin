package com.example.siguploginapp

import android.os.Bundle
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.widget.LinearLayout
import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.initialize


class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        Log.d("MyApp", "Starting")
        super.onCreate(savedInstanceState)
        Firebase.initialize(this)
        Log.d("MyApp", "Reading firebase status")
        // If already logged in, go to the home screen
        if (com.google.firebase.auth.FirebaseAuth
                .getInstance().currentUser != null) {
            showWelcome()
            return
        }

        Log.d("MyApp", "Layout")
        val layout = AuthUi.layout(this)

        val title = AuthUi.title(this, "Welcome!")
        Log.d("MyApp", "Set title")
        val loginButton = AuthUi.button(this, "Login")
        val signupButton = AuthUi.button(this, "Sign Up")

        layout.addView(title)
        layout.addView(loginButton)
        layout.addView(signupButton)

        Log.d("MyApp", "Setting click listeners")
        loginButton.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }

        signupButton.setOnClickListener {
            startActivity(Intent(this, SignupActivity::class.java))
        }

        setContentView(layout)
    }

    private fun showWelcome() {
        val layout = AuthUi.layout(this)
        val title = AuthUi.title(this, "You are logged in!")

        val logout = AuthUi.button(this, "Logout")

        layout.addView(title)
        layout.addView(logout)

        logout.setOnClickListener {
            com.google.firebase.auth.FirebaseAuth
                .getInstance().signOut()

            recreate()
        }

        setContentView(layout)
    }
}
