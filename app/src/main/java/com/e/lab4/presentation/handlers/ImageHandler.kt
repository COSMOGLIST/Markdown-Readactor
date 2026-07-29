package com.e.lab4.presentation.handlers

import android.graphics.Typeface
import android.text.Spannable
import android.text.SpannableString
import android.text.style.StyleSpan
import com.e.lab4.presentation.redactors.ZeroWidthSpan

class ImageHandler(nextHandler: Handler?) : Handler(nextHandler) {
    override fun handle(text: SpannableString): SpannableString {
        val regexLine = "!\\[(.*?)\\]\\((.*?)\\)".toRegex()

        regexLine.findAll(text).forEach {
            val start = it.range.first
            val end = it.range.last + 1

            val altStart = start + 2
            val altEnd = altStart + it.groupValues[1].length

            val imageUrl = it.groupValues[2]

            text.setSpan(
                ZeroWidthSpan(),
                start,
                start + 2,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )

            text.setSpan(
                ZeroWidthSpan(),
                altEnd,
                altEnd + 2,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )

            text.setSpan(
                ZeroWidthSpan(),
                altEnd + 2,
                end,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )

            text.setSpan(
                StyleSpan(Typeface.ITALIC),
                altStart,
                altEnd,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
        }

        return handleNext(text)
    }
}


