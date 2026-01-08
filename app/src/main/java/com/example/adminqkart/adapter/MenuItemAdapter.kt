package com.example.adminqkart.adapter

import android.content.Context
import android.util.Base64
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.adminqkart.databinding.ItemItemBinding
import com.example.adminqkart.model.AllMenu
import com.google.firebase.database.FirebaseDatabase

class MenuItemAdapter(
    private val context: Context,
    private var menuList: ArrayList<AllMenu>
) : RecyclerView.Adapter<MenuItemAdapter.MenuItemViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MenuItemViewHolder {
        val binding = ItemItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MenuItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MenuItemViewHolder, position: Int) {
        holder.bind(position)
    }

    override fun getItemCount(): Int = menuList.size

    inner class MenuItemViewHolder(private val binding: ItemItemBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(position: Int) {
            val menuItem = menuList[position]
            binding.apply {
                foodnameTextView.text = menuItem.foodName
                priceTextView.text = menuItem.foodPrice
                val imageString = menuItem.foodImage
                try {
                    val imageBytes = Base64.decode(imageString, Base64.DEFAULT)
                    Glide.with(context)
                        .load(imageBytes)
                        .into(foodImageView)
                } catch (e: IllegalArgumentException) {
                    foodImageView.setImageResource(com.google.android.material.R.drawable.mtrl_ic_error) 
                }

                deletebutton.setOnClickListener {
                    val itemPosition = adapterPosition
                    if(itemPosition != RecyclerView.NO_POSITION){
                        deleteItem(itemPosition)
                    }
                }
            }
        }
    }

    private fun deleteItem(position: Int) {
        val menuItemToDelete = menuList[position]
        val menuItemKey = menuItemToDelete.key
        if (menuItemKey != null) {
            val foodMenuReference = FirebaseDatabase.getInstance().reference.child("menu").child(menuItemKey)
            foodMenuReference.removeValue().addOnSuccessListener {
                menuList.removeAt(position)
                notifyItemRemoved(position)
                notifyItemRangeChanged(position, menuList.size)
                Toast.makeText(context, "Item Deleted Successfully", Toast.LENGTH_SHORT).show()
            }.addOnFailureListener {
                Toast.makeText(context, "Failed to delete item", Toast.LENGTH_SHORT).show()
            }
        } else {
            Toast.makeText(context, "Cannot delete item without a key", Toast.LENGTH_SHORT).show()
        }
    }
}
