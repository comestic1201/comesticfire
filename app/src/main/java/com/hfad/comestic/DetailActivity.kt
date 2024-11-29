package com.hfad.comestic

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // 獲取傳遞過來的數據
        val skinTypeName = intent.getStringExtra("skinTypeName")
        val details = intent.getStringExtra("details")

        // 設置數據到 UI
        val titleView = findViewById<TextView>(R.id.detailTitle)
        val detailsView = findViewById<TextView>(R.id.detailText)

        titleView.text = skinTypeName
        detailsView.text = details
    }
}