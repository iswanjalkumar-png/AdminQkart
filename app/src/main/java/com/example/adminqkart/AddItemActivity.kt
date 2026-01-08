package com.example.adminqkart

import android.net.Uri
import android.os.Bundle
import android.util.Base64
import android.util.Log
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.adminqkart.databinding.ActivityAddItemBinding
import com.example.adminqkart.model.AllMenu
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import java.io.IOException

class AddItemActivity : AppCompatActivity() {



    private val binding: ActivityAddItemBinding by lazy {
        ActivityAddItemBinding.inflate(layoutInflater)
    }

    private lateinit var auth: FirebaseAuth
    private lateinit var database: FirebaseDatabase

    private var imageUri: Uri? = null

    private val selectImageLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) {
            binding.selectedImage.setImageURI(uri)
            imageUri = uri
        } else {
            Toast.makeText(this, "No image selected", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()

        binding.addItemButton.setOnClickListener {
            val foodName = binding.foodNameEditText.text.toString().trim()
            val foodPrice = binding.foodPriceEditText.text.toString().trim()
            val foodDescription = binding.shortDescriptionEditText.text.toString().trim()

            if (foodName.isBlank() || foodPrice.isBlank() || foodDescription.isBlank()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (imageUri == null) {
                Toast.makeText(this, "Please select an image", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            
            uploadData(foodName, foodPrice, foodDescription)
        }

        binding.selectImage.setOnClickListener {
            selectImageLauncher.launch("image/*")
        }

        binding.backButton.setOnClickListener {
            finish()
        }
    }

    private fun uploadData(foodName: String, foodPrice: String, foodDescription: String) {
        val menuRef = database.reference.child("menu")
        val newItemKey = menuRef.push().key

        if (newItemKey == null) {
            Toast.makeText(this, "Failed to create new item key.", Toast.LENGTH_SHORT).show()
            return
        }


        var imageBase64: String? = null
        try {
            val inputStream = contentResolver.openInputStream(imageUri!!)
            val imageBytes = inputStream?.readBytes()
            inputStream?.close()
            if (imageBytes != null) {
                imageBase64 = Base64.encodeToString(imageBytes, Base64.DEFAULT)
            }
        } catch (e: IOException) {
            Log.e("AddItemActivity", "Failed to convert image to Base64", e)
            Toast.makeText(this, "Failed to process image.", Toast.LENGTH_SHORT).show()
            return
        }

        if (imageBase64 == null) {
            Toast.makeText(this, "Failed to encode image.", Toast.LENGTH_SHORT).show()
            return
        }

        val newItem = AllMenu(
            key = newItemKey,
            foodName = foodName,
            foodPrice = foodPrice,
            foodImage = imageBase64,
            shortDescription = foodDescription
        )

        menuRef.child(newItemKey).setValue(newItem).addOnSuccessListener {
            Toast.makeText(this, "Item added successfully", Toast.LENGTH_SHORT).show()
            finish()
        }.addOnFailureListener { e ->
            Log.e("AddItemActivity", "Failed to add item to database", e)
            Toast.makeText(this, "Failed to add item to database", Toast.LENGTH_SHORT).show()
        }
    }
}
