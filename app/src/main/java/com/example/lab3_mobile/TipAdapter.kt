package com.example.lab3_mobile

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TipAdapter(
    private val tips: List<Tip>,
    private val onItemClick: (Tip) -> Unit
) : RecyclerView.Adapter<TipAdapter.TipViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TipViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tip, parent, false)
        return TipViewHolder(view)
    }

    override fun onBindViewHolder(holder: TipViewHolder, position: Int) {
        val tip = tips[position]
        holder.bind(tip)
        holder.itemView.setOnClickListener { onItemClick(tip) }
    }

    override fun getItemCount() = tips.size

    class TipViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val dayNumberText: TextView = itemView.findViewById(R.id.tvDayNumber)
        private val titleText: TextView = itemView.findViewById(R.id.tvTitle)
        private val shortDescText: TextView = itemView.findViewById(R.id.tvShortDescription)
        private val imageView: ImageView = itemView.findViewById(R.id.ivTipImage)

        fun bind(tip: Tip) {

            dayNumberText.text = itemView.context.getString(R.string.day_prefix, tip.dayNumber)
            titleText.text = tip.title
            shortDescText.text = tip.shortDescription
            imageView.setImageResource(tip.imageResId)
        }
    }
}
