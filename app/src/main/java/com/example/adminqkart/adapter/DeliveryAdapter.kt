package com.example.adminqkart.adapter

import android.content.res.ColorStateList
import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.adminqkart.databinding.DeliveryItemBinding

class DeliveryAdapter(
    private val customerNames: ArrayList<String>,
    private val moneyStatus: List<String>
) : RecyclerView.Adapter<DeliveryAdapter.DeliveryViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DeliveryViewHolder {
        val binding = DeliveryItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return DeliveryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: DeliveryViewHolder, position: Int) {
        holder.bind(position)
    }

    override fun getItemCount(): Int = customerNames.size

    inner class DeliveryViewHolder(private val binding: DeliveryItemBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(position: Int) {
            binding.apply {
                // Bind the data to the views
                customerName.text = customerNames[position]
                statusMoney.text = moneyStatus[position]

                // Define the colors for each status
                val colorMap = mapOf(
                    "received" to "#4CAF50", // Green
                    "not received" to "#FF3B3B", // Red
                    // FIX: Added a comma after the "not received" entry
                    "pending" to "#FF9800" // Orange
                )

                // Get the color for the current status, defaulting to red if not found
                val currentColor = colorMap[moneyStatus[position]] ?: "#FF3B3B"
                val parsedColor = Color.parseColor(currentColor)

                // Set the text color and the background tint of the status indicator
                statusMoney.setTextColor(parsedColor)
                // FIX: Use the correct ID 'deliveryStatusIndicator' from your XML
                deliveryStatusIndicator.backgroundTintList = ColorStateList.valueOf(parsedColor)
            }
        }
    }
}
