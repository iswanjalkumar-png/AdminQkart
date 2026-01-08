package com.example.adminqkart

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.adminqkart.adapter.DeliveryAdapter
import com.example.adminqkart.databinding.ActivityOutForDeliveryBinding

class OutForDeliveryActivity : AppCompatActivity() {
    private val binding: ActivityOutForDeliveryBinding by lazy {
        ActivityOutForDeliveryBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)


        binding.backButton.setOnClickListener {
            finish()
        }


        val customerNames = arrayListOf(
            "John Doe",
            "Jane Smith",
            "Peter Jones",
            "Alice Williams"
        )
        val moneyStatus = arrayListOf(
            "received",
            "not received",
            "pending",
            "received"
        )


        val adapter = DeliveryAdapter(customerNames, moneyStatus)
        binding.deliveryRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.deliveryRecyclerView.adapter = adapter
    }
}
