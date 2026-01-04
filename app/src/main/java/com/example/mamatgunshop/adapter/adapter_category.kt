package com.example.mamatgunshop.adapter

import android.content.Context
import android.content.res.ColorStateList
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.ImageViewCompat
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.mamatgunshop.model.model_category
import com.example.mamatgunshop.R
import com.example.mamatgunshop.databinding.ViewholdingproductBinding

class adapter_category (val products: MutableList<model_category>):
    RecyclerView.Adapter<adapter_category.Viewholder>() {
    private var posEnd = -1
    private lateinit var  ctx: Context
    private var posNow = 0
    class Viewholder(val binding: ViewholdingproductBinding) :
        RecyclerView.ViewHolder(binding.root){
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): adapter_category.Viewholder {
        ctx = parent.context
        return Viewholder(ViewholdingproductBinding.inflate(LayoutInflater.from(ctx), parent, false))
    }

    override fun onBindViewHolder(holder: adapter_category.Viewholder, idx: Int) {
        holder.binding.title.text = products[idx].title
        holder.binding.title.visibility = View.VISIBLE
        ImageViewCompat.setImageTintList(holder.binding.photo, ColorStateList.valueOf(ctx.getColor(R.color.black)))
        Glide.with(holder.itemView.context).load(products[idx].picUrl).into(holder.binding.photo)
        holder.binding.root.setOnClickListener{
            notifyItemChanged(posNow)
            posNow = idx
            notifyItemChanged(posEnd)
            posEnd = posNow
        }
        if(posNow == idx){
            holder.binding.title.visibility = View.VISIBLE
            holder.binding.title.setTextColor(ctx.getColor(R.color.black))
            holder.binding.mainLayout.setBackgroundResource(R.drawable.bg_category)
            ImageViewCompat.setImageTintList(holder.binding.photo, ColorStateList.valueOf(ctx.getColor(R.color.black)))
            holder.binding.photo.setBackgroundResource(0)
        }
        else{
            ImageViewCompat.setImageTintList(holder.binding.photo, ColorStateList.valueOf(ctx.getColor(R.color.grey)))
            holder.binding.title.setTextColor(ctx.getColor(R.color.white))
            holder.binding.photo.setBackgroundResource(R.drawable.bg_grey)
            holder.binding.mainLayout.setBackgroundResource(0)
        }
    }
    override fun getItemCount(): Int = products.size
}
