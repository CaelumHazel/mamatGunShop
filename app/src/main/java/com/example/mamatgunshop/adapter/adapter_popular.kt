package com.example.mamatgunshop.adapter

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.CenterCrop
import com.bumptech.glide.request.RequestOptions
import com.example.mamatgunshop.model.model_product
import com.example.mamatgunshop.DetailActivity
import com.example.mamatgunshop.databinding.ViewholdingpopularBinding

class adapter_popular(private val products: MutableList<model_product>) :
    RecyclerView.Adapter<adapter_popular.ViewHolder>() {
    private var ctx: Context? = null
    class ViewHolder(val binding: ViewholdingpopularBinding) : RecyclerView.ViewHolder(binding.root)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        ctx = parent.context
        val binding = ViewholdingpopularBinding.inflate(LayoutInflater.from(ctx), parent, false)
        return ViewHolder(binding)
    }
    override fun onBindViewHolder(holder: ViewHolder, idx: Int) {
        holder.binding.titleItem.text = products[idx].title
        holder.binding.priceItem.text = "$" + products[idx].price.toString()
        Glide.with(holder.itemView.context).load(products[idx].picUrl[0]).apply(RequestOptions().transform(CenterCrop())).into(holder.binding.photo)
        holder.binding.root.setOnClickListener {
            val intent = Intent(ctx, DetailActivity::class.java)
            intent.putExtra("productt",products[idx])
            holder.itemView.context.startActivity(intent)
        }
    }
    override fun getItemCount(): Int = products.size
}
