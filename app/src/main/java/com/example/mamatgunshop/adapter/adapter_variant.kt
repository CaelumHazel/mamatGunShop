package com.example.mamatgunshop.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.mamatgunshop.R
import com.example.mamatgunshop.databinding.ViewholdingvariantBinding

class adapter_variant (val products: MutableList<String>):
    RecyclerView.Adapter<adapter_variant.ViewHolder>() {
    private var ctx: Context? = null
    private var posNow = 0
    private var posEnd = -1
    inner class ViewHolder (val binding: ViewholdingvariantBinding): RecyclerView.ViewHolder(binding.root)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): adapter_variant.ViewHolder {
        ctx = parent.context
        return ViewHolder(ViewholdingvariantBinding.inflate(LayoutInflater.from(ctx), parent, false))
    }
    override fun onBindViewHolder(holder: adapter_variant.ViewHolder, position: Int) {
        holder.binding.variant.text = products[position]
        holder.binding.root.setOnClickListener{
            posEnd = posNow
            posNow = position
            notifyItemChanged(posEnd)
            notifyItemChanged(posNow)
        }
        if(posNow == position){
            holder.binding.colorlyt.setBackgroundResource(R.drawable.bg_category)
            holder.binding.variant.setTextColor(ctx?.resources!!.getColor(R.color.black))
        }
        else{
            holder.binding.colorlyt.setBackgroundResource(R.drawable.bg_grey)
            holder.binding.variant.setTextColor(ctx?.resources!!.getColor(R.color.white))
        }
    }
    override fun getItemCount(): Int = products.size
}