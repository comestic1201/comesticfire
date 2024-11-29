package com.hfad.comestic

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.hfad.comestic.adapters.CircleButtonAdapter
import com.hfad.comestic.adapters.SkinKnowledgeAdapter
import com.hfad.comestic.models.ButtonItem
import com.hfad.comestic.models.SkinKnowledge

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 初始化數據並設置 RecyclerView
        setupEffectButtons()
        setupSkinTypeButtons()
        setupSkinKnowledge()
    }

    // 設置按功效的 RecyclerView
    private fun setupEffectButtons() {
        val effectList = listOf(
            ButtonItem(R.drawable.effect_1, "改善毛孔"),
            ButtonItem(R.drawable.effect_2, "美白"),
            ButtonItem(R.drawable.effect_3, "去角質"),
            ButtonItem(R.drawable.effect_4, "黑頭粉刺"),
            ButtonItem(R.drawable.effect_5, "防曬"),
            ButtonItem(R.drawable.effect_6, "去痘")
        )

        val effectRecyclerView = findViewById<RecyclerView>(R.id.effectRecyclerView)
        effectRecyclerView.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        effectRecyclerView.adapter = CircleButtonAdapter(effectList) { item ->
            navigateToEffectActivity(item.text)
        }
    }

    // 設置按膚質的 RecyclerView
    private fun setupSkinTypeButtons() {
        val skinTypeList = listOf(
            ButtonItem(R.drawable.skin_1, "化妝水"),
            ButtonItem(R.drawable.skin_2, "面膜"),
            ButtonItem(R.drawable.skin_3, "精華液"),
            ButtonItem(R.drawable.skin_4, "洗面乳"),
            ButtonItem(R.drawable.skin_5, "乳液"),
            ButtonItem(R.drawable.skin_6, "卸妝水")
        )

        val skinTypeRecyclerView = findViewById<RecyclerView>(R.id.skinTypeRecyclerView)
        skinTypeRecyclerView.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        skinTypeRecyclerView.adapter = CircleButtonAdapter(skinTypeList) { item ->
            navigateToSkinTypeActivity(item.text)
        }
    }

    // 設置小知識的 RecyclerView
    private fun setupSkinKnowledge() {
        val knowledgeList = listOf(
            SkinKnowledge(
                skinTypeImage = R.drawable.dry_skin,
                skinTypeName = "乾性肌膚",
                description = "乾性肌膚容易缺水，常表現為緊繃或脫皮。",
                details = """
                    特徵:
                    • 整臉皮膚缺水，常感覺緊繃、粗糙甚至脫皮。
                    • 毛孔細小，油脂分泌少，容易出現細紋和早期老化。
                    
                    護理重點:
                    • 加強補水和鎖水，重建肌膚屏障。
                    • 避免過度清潔，選用滋潤型潔面產品。
                """.trimIndent(),
                recommendedProducts = "推薦產品：保濕霜、滋潤型乳液。"
            ),
            SkinKnowledge(
                skinTypeImage = R.drawable.oily_skin,
                skinTypeName = "油性肌膚",
                description = "油性肌膚容易出油，毛孔粗大，偶爾長痘。",
                details = """
                    特徵:
                    • 全臉皮脂分泌旺盛，尤其是T區（額頭、鼻子、下巴）最為明顯。
                    • 毛孔粗大，易因油脂堆積而形成黑頭或粉刺。
                    
                    護理重點:
                    • 控制多餘油脂分泌，但避免過度去油造成水油失衡。
                    • 使用清爽且控油的產品，同時保持適度保濕。
                """.trimIndent(),
                recommendedProducts = "推薦產品：控油乳液、深層清潔面膜。"
            ),
            SkinKnowledge(
                skinTypeImage = R.drawable.normal_skin,
                skinTypeName = "中性肌膚",
                description = "中性肌膚水油平衡，適合多數護膚品。",
                details = """
                    特徵:
                    • 最理想的膚質，皮膚狀態平衡，既不會過於乾燥也不會過於油膩。
                    • 毛孔較為細小，肌膚觸感平滑柔軟，膚色均勻明亮。
                    
                    護理重點:
                    • 保持水油平衡，避免過度清潔或過度保養。
                    • 注重保濕，選擇溫和且基礎的護膚產品。
                """.trimIndent(),
                recommendedProducts = "推薦產品：基礎保濕霜、溫和型潔面乳。"
            ),
            SkinKnowledge(
                skinTypeImage = R.drawable.combination_skin,
                skinTypeName = "混合肌膚",
                description = "混合肌膚 T 區出油，兩頰乾燥，需分區護理。",
                details = """
                特徵:
                • T區（額頭、鼻子、下巴）油膩，毛孔明顯；兩頰乾燥或正常。
                • 肌膚表現不均衡，部分部位可能同時出現痘痘和乾燥問題。
                
                護理重點:
                • 分區護理，T區控油，兩頰保濕。
                • 選擇輕盈的護膚品，避免給肌膚增加負擔。
            """.trimIndent(),
                recommendedProducts = "推薦產品：輕盈型乳液、控油面膜。"
            ),
            SkinKnowledge(
                skinTypeImage = R.drawable.sensitive_skin,
                skinTypeName = "敏感肌",
                description = "敏感肌膚容易受刺激，需選用低敏產品。",
                details = """
                特徵:
                • 容易受外界環境影響，如溫度變化、紫外線、空氣污染或化妝品成分。
                • 經常伴隨泛紅、刺痛、乾癢甚至脫皮等現象。
                
                護理重點:
                • 減少刺激，選用無添加香料、酒精和色素的產品。
                • 加強肌膚屏障修復，注重保濕和鎮定。
            """.trimIndent(),
                recommendedProducts = "推薦產品：低敏乳液、舒緩型面霜。"
            )
            // 添加更多膚質數據...
        )

        val skinKnowledgeRecyclerView = findViewById<RecyclerView>(R.id.skinKnowledgeRecyclerView)
        skinKnowledgeRecyclerView.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        skinKnowledgeRecyclerView.adapter = SkinKnowledgeAdapter(knowledgeList)
    }

    // 功效按鈕跳轉邏輯
    private fun navigateToEffectActivity(effect: String) {
        val activityClass = when (effect) {
            "改善毛孔" -> PoreImprovementActivity::class.java
            "美白" -> WhiteningActivity::class.java
            "去角質" -> ExfoliationActivity::class.java
            "黑頭粉刺" -> BlackheadControlActivity::class.java
            "防曬" -> SunscreenActivity::class.java
            "去痘" -> AcneTreatmentActivity::class.java
            else -> null
        }
        activityClass?.let { startActivity(Intent(this, it)) }
    }

    // 膚質按鈕跳轉邏輯
    private fun navigateToSkinTypeActivity(skinType: String) {
        val activityClass = when (skinType) {
            "化妝水" -> TonerActivity::class.java
            "面膜" -> FaceMaskActivity::class.java
            "精華液" -> SerumActivity::class.java
            "洗面乳" -> FacialCleanserActivity::class.java
            "乳液" -> LotionActivity::class.java
            "卸妝水" -> MakeupRemoverActivity::class.java
            else -> null
        }
        activityClass?.let { startActivity(Intent(this, it)) }
    }
}
