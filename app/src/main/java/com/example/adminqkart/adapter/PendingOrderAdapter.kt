package com.example.adminqkart.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.adminqkart.databinding.PendingOrdersItemBinding

class PendingOrderAdapter(
    private val customerNames: ArrayList<String>,
    private val quantities: ArrayList<String>,
    private val foodImages: ArrayList<Int>,
    private val foodPrices: ArrayList<String>
) : RecyclerView.Adapter<PendingOrderAdapter.PendingOrderViewHolder>() {


    inner class PendingOrderViewHolder(private val binding: PendingOrdersItemBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(position: Int) {
            binding.apply {
                // Bind all the data to the views in the layout
                customerName.text = customerNames[position]
                quantityValue.text = quantities[position]
                priceValue.text = foodPrices[position]
                orderFoodImage.setImageResource(foodImages[position])

                acceptButton.setOnClickListener {

                    Toast.makeText(binding.root.context, "Order Accepted!", Toast.LENGTH_SHORT).show()
                    // TODO: Add logic here to remove the item from the list or update its status
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PendingOrderViewHolder {

        val binding = PendingOrdersItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PendingOrderViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PendingOrderViewHolder, position: Int) {
        holder.bind(position)
    }

    override fun getItemCount(): Int = customerNames.size
}
