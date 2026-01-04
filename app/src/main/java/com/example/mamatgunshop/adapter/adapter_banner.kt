package com.example.mamatgunshop.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.CenterInside
import com.bumptech.glide.request.RequestOptions
import com.example.mamatgunshop.model.model_banner
import com.example.mamatgunshop.R

class adapter_banner(private var mod_banner: List<model_banner>, private val vp2: ViewPager2) : RecyclerView.Adapter<adapter_banner.BannerViewHolder>() {
    private lateinit var ctx: Context
    private val run = Runnable{
        mod_banner = mod_banner
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BannerViewHolder {
        ctx = parent.context
        return BannerViewHolder(LayoutInflater.from(ctx).inflate(R.layout.bannerlist, parent, false))
    }
    override fun onBindViewHolder(holder: BannerViewHolder, idx: Int) {
        holder.setImage(mod_banner[idx], ctx)
        if(idx == mod_banner.lastIndex-1){
            vp2.post(run)
        }
    }
    override fun getItemCount(): Int = mod_banner.size
    class BannerViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        fun setImage(sliderItems: model_banner, context: Context){
            Glide.with(context).load(sliderItems.url).apply(RequestOptions().transform(CenterInside())).into(itemView.findViewById(R.id.imageViewBanner))
        }
    }
}
