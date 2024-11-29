package com.hfad.comestic.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.hfad.comestic.R
import com.hfad.comestic.models.ButtonItem

class CircleButtonAdapter(
    private val itemList: List<ButtonItem>,
    private val onItemClick: (ButtonItem) -> Unit
) : RecyclerView.Adapter<CircleButtonAdapter.CircleButtonViewHolder>() {

    class CircleButtonViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val circleButton: ImageButton = itemView.findViewById(R.id.circleButton)
        val buttonText: TextView = itemView.findViewById(R.id.buttonText)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CircleButtonViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_circle_button, parent, false)
        return CircleButtonViewHolder(view)
    }

    override fun onBindViewHolder(holder: CircleButtonViewHolder, position: Int) {
        val item = itemList[position]
        holder.circleButton.setImageResource(item.imageResId)
        holder.buttonText.text = item.text
        holder.circleButton.setOnClickListener { onItemClick(item) }
    }

    override fun getItemCount() = itemList.size
}