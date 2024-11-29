package com.hfad.comestic.ui.theme

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.hfad.comestic.MainActivity
import com.hfad.comestic.R

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        val signInButton = findViewById<Button>(R.id.signInButton)
        signInButton.setOnClickListener {
            // 點擊按鈕後跳轉到首頁
            startActivity(Intent(this, MainActivity::class.java))
            finish() // 結束當前活動，避免返回到啟動頁
        }
    }
}