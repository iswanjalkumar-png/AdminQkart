package com.example.adminqkart

import android.graphics.Color
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.adminqkart.databinding.ActivityAdminProfileBinding

class AdminProfileActivity : AppCompatActivity() {

    private val binding: ActivityAdminProfileBinding by lazy {
        ActivityAdminProfileBinding.inflate(layoutInflater)
    }
    private var isEditMode = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        // Set initial data
        binding.name.setText("Admin User")
        binding.address.setText("123 QKart Street")
        binding.emailEditText.setText("admin@example.com")
        binding.phoneEditText.setText("9876543210")
        binding.passwordEditText.setText("123456")

        // Handle back button click
        binding.backButton.setOnClickListener {
            finish()
        }

        // Handle "Edit Profile" text click
        binding.editProfileSubtitle.setOnClickListener {
            isEditMode = !isEditMode
            enableEditMode(isEditMode)
        }

        // Handle save button click
        binding.saveButton.setOnClickListener {
            // Get updated values
            val updatedName = binding.name.text.toString()
            val updatedAddress = binding.address.text.toString()
            val updatedPhone = binding.phoneEditText.text.toString()
            val updatedPassword = binding.passwordEditText.text.toString()

            // TODO: Add logic here to save the updated data (e.g., to Firebase)

            // After saving, disable edit mode
            isEditMode = false
            enableEditMode(false)
        }
    }

    private fun enableEditMode(enable: Boolean) {
        binding.apply {
            name.isEnabled = enable
            address.isEnabled = enable
            phoneEditText.isEnabled = enable
            passwordEditText.isEnabled = enable

            val editableColor = Color.BLACK
            val nonEditableColor = Color.parseColor("#808080") // Gray

            name.setTextColor(if (enable) editableColor else nonEditableColor)
            address.setTextColor(if (enable) editableColor else nonEditableColor)
            phoneEditText.setTextColor(if (enable) editableColor else nonEditableColor)
            passwordEditText.setTextColor(if (enable) editableColor else nonEditableColor)

            saveButton.visibility = if (enable) View.VISIBLE else View.GONE
        }
    }
}
