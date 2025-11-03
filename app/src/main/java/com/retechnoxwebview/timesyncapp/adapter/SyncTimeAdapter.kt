package com.retechnoxwebview.timesyncapp.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.retechnoxwebview.timesyncapp.data.SyncTime
import com.retechnoxwebview.timesyncapp.databinding.ItemSyncTimeBinding

class SyncTimeAdapter(private var items: List<SyncTime>) :
    RecyclerView.Adapter<SyncTimeAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemSyncTimeBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemSyncTimeBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.binding.textTime.text = items[position].timeText
    }

    override fun getItemCount(): Int = items.size

    fun updateData(newItems: List<SyncTime>) {
        items = newItems
        notifyDataSetChanged()
    }
}