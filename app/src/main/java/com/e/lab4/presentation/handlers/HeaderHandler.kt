package com.e.lab4.presentation.handlers

import android.graphics.Typeface
import android.text.Spannable
import android.text.SpannableString
import android.text.style.RelativeSizeSpan
import android.text.style.StyleSpan
import com.e.lab4.presentation.redactors.ZeroWidthSpan

class HeaderHandler(private val headerLevel: Int, nextHandler: Handler?) : Handler(nextHandler) {
    override fun handle(text: SpannableString): SpannableString {
        val regexLine = Regex('^' + "#".repeat(headerLevel) + " (.+?)\n", RegexOption.MULTILINE)

        regexLine.findAll(text).forEach {
            val start = it.range.first
            val end = it.range.last + 1

            text.setSpan(
                StyleSpan(Typeface.BOLD),
                start + headerLevel + 1,
                end,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )

            text.setSpan(
                RelativeSizeSpan(2.0f - 1.0f/5.0f * (headerLevel - 1.0f)),
                start, end,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )

            text.setSpan(
                ZeroWidthSpan(),
                start,
                start + headerLevel + 1,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )
        }

        return handleNext(text)
    }
}
