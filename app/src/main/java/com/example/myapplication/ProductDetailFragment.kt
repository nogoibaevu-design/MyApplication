package com.example.myapplication.fragments

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.myapplication.R
import com.example.myapplication.model.Product

class ProductDetailFragment : Fragment(R.layout.fragment_detail) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val product = arguments?.getSerializable("product") as? Product

        view.findViewById<TextView>(R.id.detName).text = product?.name
        view.findViewById<TextView>(R.id.detPrice).text = "${product?.price}$"
        view.findViewById<TextView>(R.id.detDesc).text = product?.description

        view.findViewById<Button>(R.id.btnBack).setOnClickListener {
            findNavController().navigateUp()
        }
    }
}