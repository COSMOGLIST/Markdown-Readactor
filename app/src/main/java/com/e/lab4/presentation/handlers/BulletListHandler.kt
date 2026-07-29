package com.e.lab4.presentation.handlers

import android.text.SpannableString
import android.text.SpannableStringBuilder
import android.text.Spanned
import com.e.lab4.presentation.redactors.BulletSpan

class BulletListHandler(nextHandler: Handler?) : Handler(nextHandler) {
    override fun handle(text: SpannableString): SpannableString {
        val spannableBuilder = SpannableStringBuilder(text)
        val regex = "^( *)- (.*)\\n?".toRegex(RegexOption.MULTILINE)

        regex.findAll(text).forEach {
            val start = it.range.first + it.groupValues[1].length
            val end = start + 1

            spannableBuilder.setSpan(
                BulletSpan(),
                start,
                end,
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
            )
        }

        return handleNext(SpannableString(spannableBuilder))
    }
}

