package com.example.adminqkart

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.adminqkart.adapter.MenuItemAdapter
import com.example.adminqkart.databinding.ActivityAllItemBinding
import com.example.adminqkart.model.AllMenu
import com.google.firebase.database.*

class AllItemActivity : AppCompatActivity() {

    private lateinit var databaseReference: DatabaseReference
    private var menuItems: ArrayList<AllMenu> = ArrayList()

    private val binding: ActivityAllItemBinding by lazy {
        ActivityAllItemBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        databaseReference = FirebaseDatabase.getInstance().reference.child("menu")

        retrieveMenuItems()

        binding.backButton.setOnClickListener {
            finish()
        }
    }

    private fun retrieveMenuItems() {
        databaseReference.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {

                menuItems.clear()

                for (foodSnapshot in snapshot.children) {
                    val menuItem = foodSnapshot.getValue(AllMenu::class.java)
                    menuItem?.let {
                        menuItems.add(it)
                    }
                }

                setAdapter()
            }

            override fun onCancelled(error: DatabaseError) {
                Log.d("DatabaseError", "Error: ${error.message}")
                Toast.makeText(this@AllItemActivity, "Failed to load menu items.", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun setAdapter() {
        if (menuItems.isNotEmpty()){
            val adapter = MenuItemAdapter(this, menuItems)
            binding.MenuRecyclerView.layoutManager = LinearLayoutManager(this)
            binding.MenuRecyclerView.adapter = adapter
        } else {
            Toast.makeText(this, "No menu items found.", Toast.LENGTH_SHORT).show()
        }
    }
}
