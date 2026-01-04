package com.example.mamatgunshop

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mamatgunshop.adapter.adapter_banner
import com.example.mamatgunshop.adapter.adapter_variant
import com.example.mamatgunshop.databinding.ActivityDetailBinding
import com.example.mamatgunshop.model.model_banner
import com.example.mamatgunshop.model.model_product

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding
    private lateinit var product: model_product

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        product = intent.getParcelableExtra("productt")!!
        binding.textView4.text = product.title
        binding.price.text = "$${product.price}"
        binding.deskripsi.text = product.description
        binding.back.setOnClickListener {
            finish()
        }
        val sliderProduct = ArrayList<model_banner>()
        for (link in product.picUrl)
            sliderProduct.add(model_banner(link))
        binding.slider.adapter = adapter_banner(sliderProduct, binding.slider)
        binding.slider.clipToPadding = false
        binding.slider.clipChildren = false
        binding.slider.offscreenPageLimit = 3
        binding.slider.getChildAt(0).overScrollMode = RecyclerView.OVER_SCROLL_NEVER
        val variant = ArrayList<String>()
        for (variants in product.variant) {
            variant.add(variants.toString())
        }
        val color = ArrayList<String>()
        for (link in product.picUrl) {
            color.add(link)
        }
        binding.listSize.adapter = adapter_variant(variant)
        binding.listSize.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)

    }
}
