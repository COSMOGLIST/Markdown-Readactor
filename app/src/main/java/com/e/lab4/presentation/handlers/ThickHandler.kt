package com.e.lab4.presentation.handlers

import android.graphics.Typeface
import android.text.Spannable
import android.text.SpannableString
import android.text.style.StyleSpan
import com.e.lab4.presentation.redactors.ZeroWidthSpan

class ThickHandler(nextHandler: Handler?) : Handler(nextHandler) {
    override fun handle(text: SpannableString): SpannableString {
        val regexThick = "(\\*\\*(.*?)\\*\\*)|(__(.*?)__)".toRegex()
        regexThick.findAll(text).forEach {
            val start = it.range.first
            val end = it.range.last + 1

            text.setSpan(
                StyleSpan(Typeface.BOLD),
                start + 2,
                end - 2,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )
            text.setSpan(
                ZeroWidthSpan(),
                start,
                start + 2,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )

            text.setSpan(
                ZeroWidthSpan(),
                end - 2,
                end,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )
        }

        return handleNext(text)
    }
}