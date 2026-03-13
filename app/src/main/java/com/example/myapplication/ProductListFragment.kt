package com.example.myapplication.fragments

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.R
import com.example.myapplication.adapter.ProductAdapter
import com.example.myapplication.model.Product

class ProductListFragment : Fragment(R.layout.fragment_list) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val products = listOf(
            Product("Phone", 500, "Smartphone with good camera"),
            Product("Laptop", 1200, "Powerful laptop for work"),
            Product("Headphones", 150, "Wireless headphones"),
            Product("Keyboard", 80, "Mechanical keyboard")
        )

        val rv = view.findViewById<RecyclerView>(R.id.recyclerView)
        rv.layoutManager = LinearLayoutManager(context)
        rv.adapter = ProductAdapter(products) { product ->
            val bundle = Bundle().apply { putSerializable("product", product) }
            findNavController().navigate(R.id.action_list_to_detail, bundle)
        }
    }
}