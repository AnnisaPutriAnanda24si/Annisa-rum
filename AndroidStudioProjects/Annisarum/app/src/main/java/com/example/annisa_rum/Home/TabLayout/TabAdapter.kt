package com.example.annisa_rum.Home.TabLayout

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.annisa_rum.databinding.ItemTabBinding

class TabAdapter(
    private val itemList: List<TabModel>,
    private val onItemClick: (TabModel) -> Unit
) : RecyclerView.Adapter<TabAdapter.ProductViewHolder>() {

    inner class ProductViewHolder(val binding: ItemTabBinding)
        : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ItemTabBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ProductViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val item = itemList[position]
        with(holder.binding) {
            tvItemName.text = item.address
            tvItemDesc.text = item.size

            Glide.with(holder.itemView.context)
                .load(item.imageUrl)
                .into(imgItem)

            root.setOnClickListener {
                onItemClick(item)
            }
        }
    }
    override fun getItemCount(): Int = itemList.size
}