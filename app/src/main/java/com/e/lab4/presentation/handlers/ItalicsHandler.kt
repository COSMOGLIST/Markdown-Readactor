package com.e.lab4.presentation.handlers

import android.graphics.Typeface
import android.text.Spannable
import android.text.SpannableString
import android.text.style.StyleSpan
import com.e.lab4.presentation.redactors.ZeroWidthSpan

class ItalicsHandler(nextHandler: Handler?) : Handler(nextHandler) {
    override fun handle(text: SpannableString): SpannableString {
        val regexItalic = "(\\*(.*?)\\*)|(_(.*?)_)".toRegex()
        regexItalic.findAll(text).forEach {
            val start = it.range.first
            val end = it.range.last + 1

            text.setSpan(
                StyleSpan(Typeface.ITALIC),
                start + 1,
                end - 1,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )
            text.setSpan(
                ZeroWidthSpan(),
                start,
                start + 1,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )

            text.setSpan(
                ZeroWidthSpan(),
                end - 1,
                end,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )
        }

        return handleNext(text)
    }
}