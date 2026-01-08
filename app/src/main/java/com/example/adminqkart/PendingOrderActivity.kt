package com.example.adminqkart

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager// FIX: Import the adapter from its correct package
import com.example.adminqkart.adapter.PendingOrderAdapter
import com.example.adminqkart.databinding.ActivityPendingOrderBinding

class PendingOrderActivity : AppCompatActivity() {

    private val binding: ActivityPendingOrderBinding by lazy {
        ActivityPendingOrderBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        binding.backButton.setOnClickListener {
            finish()
        }


        val customerNames = arrayListOf("John Doe", "Jane Smith", "Peter Jones")
        val quantities = arrayListOf("2", "1", "5")
        val foodImages = arrayListOf(R.drawable.pizzax, R.drawable.burger, R.drawable.maggie)
        val foodPrices = arrayListOf("Rs. 400", "Rs. 100", "Rs. 250")


        val adapter = PendingOrderAdapter(customerNames, quantities, foodImages, foodPrices)

        binding.pendingOrderRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.pendingOrderRecyclerView.adapter = adapter
    }
}
