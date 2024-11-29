package com.hfad.comestic


import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Path
import android.util.AttributeSet
import android.view.View

class ArcTextView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = android.graphics.Color.BLACK // 文字顏色
        textSize = 70f // 文字大小
        textAlign = Paint.Align.CENTER
    }

    private val path = Path()

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        // 定義圓弧路徑
        val width = width.toFloat()
        val height = height.toFloat()
        val radius = Math.min(width, height) / 2.5f // 半徑大小

        path.reset()
        // 定義圓弧的起始角度和方向
        path.addArc(
            width / 4,  // 圓弧左上角 X
            height / 3, // 圓弧左上角 Y
            width * 3 / 4, // 圓弧右下角 X
            height * 1.1f, // 圓弧右下角 Y
            180f, // 起始角度 (文字從左向右排列)
            180f  // 弧度範圍
        )

        // 繪製文字在圓弧上
        canvas.drawTextOnPath(
            "美   麗   配   方", // 文字內容
            path,
            0f, // 起始偏移量
            0f, // 基線偏移量
            textPaint
        )
    }
}
