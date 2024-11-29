package com.hfad.comestic.models

data class SkinKnowledge(
    val skinTypeImage: Int, // 圖片資源 ID
    val skinTypeName: String, // 膚質名稱
    val description: String, // 膚質介紹
    val details: String,
    val recommendedProducts: String // 推薦化妝品


)
