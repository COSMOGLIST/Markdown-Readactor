package com.e.lab4.presentation.redactors

import android.graphics.Canvas
import android.graphics.Paint
import android.text.style.ReplacementSpan

class BulletSpan : ReplacementSpan() {

    override fun getSize(
        paint: Paint,
        text: CharSequence?,
        start: Int,
        end: Int,
        fm: Paint.FontMetricsInt?
    ): Int {
        return paint.measureText("•").toInt()
    }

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
        canvas.drawText("•", x, y.toFloat(), paint)
    }
}
