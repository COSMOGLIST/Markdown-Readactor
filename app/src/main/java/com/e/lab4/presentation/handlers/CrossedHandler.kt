package com.e.lab4.presentation.handlers

import android.text.Spannable
import android.text.SpannableString
import android.text.style.StrikethroughSpan
import com.e.lab4.presentation.redactors.ZeroWidthSpan

class CrossedHandler(nextHandler: Handler?) : Handler(nextHandler) {
    override fun handle(text: SpannableString): SpannableString {
        val regexCrossed = "~~(.*?)~~".toRegex()
        regexCrossed.findAll(text).forEach {
            val start = it.range.first
            val end = it.range.last + 1

            text.setSpan(
                StrikethroughSpan(),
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