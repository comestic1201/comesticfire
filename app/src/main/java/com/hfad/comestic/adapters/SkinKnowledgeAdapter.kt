package com.hfad.comestic.adapters

import android.app.AlertDialog
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.hfad.comestic.R
import com.hfad.comestic.models.SkinKnowledge

class SkinKnowledgeAdapter(
    private val knowledgeList: List<SkinKnowledge>
) : RecyclerView.Adapter<SkinKnowledgeAdapter.KnowledgeViewHolder>() {

    class KnowledgeViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val skinTypeImage: ImageView = view.findViewById(R.id.skinTypeImage)
        val skinTypeName: TextView = view.findViewById(R.id.skinTypeName)
        val skinDescription: TextView = view.findViewById(R.id.skinDescription)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): KnowledgeViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_skin_knowledge, parent, false)
        return KnowledgeViewHolder(view)
    }

    override fun onBindViewHolder(holder: KnowledgeViewHolder, position: Int) {
        val item = knowledgeList[position]
        holder.skinTypeImage.setImageResource(item.skinTypeImage)
        holder.skinTypeName.text = item.skinTypeName
        holder.skinDescription.text = item.description


        holder.itemView.setOnClickListener {
            showDetailsDialog(holder.itemView.context, item)
        }
    }

    override fun getItemCount(): Int = knowledgeList.size


    private fun showDetailsDialog(context: Context, item: SkinKnowledge) {
        val dialogView = LayoutInflater.from(context).inflate(R.layout.dialog_skin_knowledge, null)
        val imageView = dialogView.findViewById<ImageView>(R.id.dialogImage)
        val titleView = dialogView.findViewById<TextView>(R.id.dialogTitle)
        val descriptionView = dialogView.findViewById<TextView>(R.id.dialogDescription)


        imageView.setImageResource(item.skinTypeImage)
        titleView.text = item.skinTypeName
        descriptionView.text = item.details // 显示详细信息


        AlertDialog.Builder(context)
            .setView(dialogView)
            .setPositiveButton("關閉") { dialog, _ -> dialog.dismiss() }
            .show()
    }
}

