package com.e.lab4.presentation.redactors

import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.RectF
import android.text.style.ReplacementSpan

class TableCellSpan(
    private val cellText: String,
    private val cellWidth: Float,
    private val paint: Paint
) : ReplacementSpan() {

    private val padding = 16

    override fun getSize(
        paint: Paint,
        text: CharSequence?,
        start: Int,
        end: Int,
        fm: Paint.FontMetricsInt?
    ) = cellWidth.toInt()

    override fun draw(
        canvas: Canvas,
        text: CharSequence?,
        start: Int,
        end: Int,
        x: Float,
        top: Int,
        y: Int,
        bottom: Int,
        paint: Paint
    ) {
        val rect = RectF(
            x,
            top.toFloat(),
            x + cellWidth,
            bottom.toFloat()
        )
        this.paint.style = Paint.Style.STROKE
        canvas.drawRect(rect, this.paint)
        this.paint.style = Paint.Style.FILL
        val textX = x + padding
        val textY = y.toFloat()
        canvas.drawText(cellText, textX, textY, this.paint)
    }
}
