package com.example.adminqkart

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.adminqkart.databinding.ActivitySignUpBinding
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.auth.ktx.auth


class SignUpActivity : AppCompatActivity() {
    private val binding: ActivitySignUpBinding by lazy {
        ActivitySignUpBinding.inflate(layoutInflater)
    }
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        auth = Firebase.auth

        binding.signupButton.setOnClickListener {
            val email = binding.emailEditText.text.toString().trim()
            val password = binding.passwordEditText.text.toString().trim()
            val ownerName = binding.ownerNameEditText.text.toString().trim()
            val restaurantName = binding.restaurantNameEditText.text.toString().trim()

            if (email.isBlank() || password.isBlank() || ownerName.isBlank() || restaurantName.isBlank()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            } else {
                auth.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener(this) { task ->
                        if (task.isSuccessful) {
                            // Sign in success
                            Log.d("SignUpActivity", "createUserWithEmail:success")
                            Toast.makeText(this, "Account Created Successfully!", Toast.LENGTH_SHORT).show()
                            // TODO: Save owner and restaurant name to database
                            startActivity(Intent(this, MainActivity::class.java))
                            finish()
                        } else {

                            Log.w("SignUpActivity", "createUserWithEmail:failure", task.exception)
                            Toast.makeText(
                                baseContext,
                                "Authentication failed: ${task.exception?.message}",
                                Toast.LENGTH_SHORT,
                            ).show()
                        }
                    }
            }
        }

        binding.donthavebutton.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }

        val locationList = arrayOf("Ramdhani Tea Stall", "Barista", "Chaupati")
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, locationList)
        binding.autoCompleteTextView.setAdapter(adapter)
    }
}
