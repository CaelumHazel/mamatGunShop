package com.example.mamatgunshop

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.CompositePageTransformer
import androidx.viewpager2.widget.MarginPageTransformer
import com.example.mamatgunshop.model.model_banner
import com.example.mamatgunshop.adapter.adapter_banner
import com.example.mamatgunshop.adapter.adapter_category
import com.example.mamatgunshop.adapter.adapter_popular
import com.example.mamatgunshop.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private val view = vm()
    private lateinit var binding:ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.progressBarBanner.visibility = View.VISIBLE
        view.banners.observe(this, Observer{ items ->
            bannerList(items)
            binding.progressBarBanner.visibility = View.GONE
        })
        binding.progressBarBrands.visibility = View.VISIBLE
        view.product.observe(this, Observer{
            binding.viewBrands.layoutManager = LinearLayoutManager(this@MainActivity, LinearLayoutManager.HORIZONTAL, false)
            binding.viewBrands.adapter = adapter_category(it)
            binding.progressBarBrands.visibility = View.GONE
        })
        binding.progressBarRecommendations.visibility = View.VISIBLE
        view.popular.observe(this, Observer{
            binding.viewRecommendations.layoutManager = GridLayoutManager(this@MainActivity, 2)
            binding.viewRecommendations.adapter = adapter_popular(it)
            binding.progressBarRecommendations.visibility = View.GONE
        })
        view.getBanner()
        view.getBrand()
        view.getPopuler()
    }
    private fun bannerList(images: List<model_banner>){
        binding.viewPagerSlider.adapter = adapter_banner(images, binding.viewPagerSlider)
        binding.viewPagerSlider.clipToPadding = false
        binding.viewPagerSlider.clipChildren = false
        binding.viewPagerSlider.offscreenPageLimit = 3
        binding.viewPagerSlider.getChildAt(0).overScrollMode = RecyclerView.OVER_SCROLL_NEVER
        binding.viewPagerSlider.setPageTransformer(CompositePageTransformer().apply {addTransformer(MarginPageTransformer(40))})
    }
}