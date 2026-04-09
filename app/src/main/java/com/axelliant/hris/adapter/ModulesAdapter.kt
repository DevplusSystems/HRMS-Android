package com.axelliant.hris.adapter

import android.content.res.ColorStateList
import android.graphics.drawable.GradientDrawable
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.axelliant.hris.R
import com.axelliant.hris.callback.AdapterItemClick
import com.axelliant.hris.databinding.ModulesRowBinding
import com.axelliant.hris.model.Modules

class ModulesAdapter(
    private val list: List<Modules>,
    private val itemClick: AdapterItemClick
) : RecyclerView.Adapter<ModulesAdapter.ModuleViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ModuleViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val binding = ModulesRowBinding.inflate(layoutInflater, parent, false)
        return ModuleViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ModuleViewHolder, position: Int) {
        holder.bind(list[position])

        holder.binding.lyModule.setOnClickListener {
            val adapterPosition = holder.adapterPosition
            if (adapterPosition != RecyclerView.NO_POSITION) {
                itemClick.onItemClick(list[adapterPosition], adapterPosition)
            }
        }
    }

    override fun getItemCount(): Int = list.size

    class ModuleViewHolder(
        val binding: ModulesRowBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Modules) {
            // Set text content
            binding.tvModule.text = item.name
            binding.tvDescription.text = item.description

            // Set icon with tint support
            binding.ivLoc.setImageDrawable(item.drawable)

            binding.ivLoc.backgroundTintList = ColorStateList.valueOf(
                ContextCompat.getColor(itemView.context, item.iconBgColor)
            )
        }
    }
}