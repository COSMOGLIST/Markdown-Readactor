package com.e.lab4.presentation.handlers

import android.graphics.Color
import android.text.Spannable
import android.text.SpannableString
import android.text.SpannableStringBuilder
import android.text.style.ForegroundColorSpan

class NumericListHandler(nextHandler: Handler?) : Handler(nextHandler) {
    override fun handle(text: SpannableString): SpannableString {
        val spannableBuilder = SpannableStringBuilder(text)
        val regex = "^( *)(\\d+)\\. (.*)\n?".toRegex(RegexOption.MULTILINE)

        regex.findAll(spannableBuilder).toList().asReversed().forEach {
            val indent = it.groupValues[1]

            val start = it.range.first

            val bulletStart = start + indent.length
            spannableBuilder.setSpan(
                ForegroundColorSpan(Color.GRAY),
                bulletStart,
                bulletStart + 2,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )
        }

        return handleNext(SpannableString(spannableBuilder))
    }
}