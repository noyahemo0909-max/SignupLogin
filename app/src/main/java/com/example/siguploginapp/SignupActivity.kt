package com.example.siguploginapp

import android.os.Bundle
import android.content.Intent
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class SignupActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        auth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()

        val layout = AuthUi.layout(this)

        val title = AuthUi.title(this, "Create Account")

        val username = AuthUi.field(this, "Username")
        val email = AuthUi.field(this, "Email")
        val password = AuthUi.field(this, "Password", true)

        val signupButton = AuthUi.button(this, "Sign Up")
        val loginButton = AuthUi.button(this, "Already have an account? Login")

        layout.addView(title)
        layout.addView(username)
        layout.addView(email)
        layout.addView(password)
        layout.addView(signupButton)
        layout.addView(loginButton)

        setContentView(layout)

        signupButton.setOnClickListener {

            val userName = username.text.toString().trim()
            val userEmail = email.text.toString().trim()
            val userPassword = password.text.toString()

            if (userName.isEmpty() ||
                userEmail.isEmpty() ||
                userPassword.isEmpty()) {

                Toast.makeText(
                    this,
                    "Please fill in all fields",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            if (userPassword.length < 6) {
                Toast.makeText(
                    this,
                    "Password must be at least 6 characters",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            auth.createUserWithEmailAndPassword(
                userEmail,
                userPassword
            ).addOnCompleteListener { task ->

                if (task.isSuccessful) {

                    val uid = auth.currentUser!!.uid

                    val user = hashMapOf(
                        "username" to userName,
                        "email" to userEmail
                    )

                    db.collection("users")
                        .document(uid)
                        .set(user)
                        .addOnSuccessListener {

                            Toast.makeText(
                                this,
                                "Account created successfully!",
                                Toast.LENGTH_SHORT
                            ).show()

                            startActivity(
                                Intent(this, MainActivity::class.java)
                            )

                            finishAffinity()
                        }
                        .addOnFailureListener { error ->

                            Toast.makeText(
                                this,
                                "Profile save failed: ${error.message}",
                                Toast.LENGTH_LONG
                            ).show()
                        }

                } else {

                    Toast.makeText(
                        this,
                        task.exception?.message ?: "Signup failed",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }

        loginButton.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }
    }
}