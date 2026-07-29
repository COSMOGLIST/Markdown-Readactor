package com.e.lab4.presentation.redactors

import android.graphics.drawable.Drawable
import android.text.Spannable
import android.text.SpannableStringBuilder
import android.text.style.ImageSpan
import android.widget.TextView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.target.CustomTarget
import com.bumptech.glide.request.transition.Transition

class ImageInjector(
    private val editText: TextView,
) {

    fun applyImageSpans(text: SpannableStringBuilder) {
        val regex = "!\\[(.*?)\\]\\((.*?)\\)".toRegex()

        regex.findAll(text).toList().asReversed().forEach { matchResult ->
            val start = matchResult.range.first
            val end = matchResult.range.last + 1

            val altText = matchResult.groupValues[1]
            val imageUrl = matchResult.groupValues[2]

            val altStart = start + 2
            val altEnd = altStart + altText.length
            val urlStart = altEnd + 2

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
                urlStart,
                end,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )

            text.setSpan(
                ZeroWidthSpan(),
                altStart,
                altEnd,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )

            Glide.with(editText.context)
                .asDrawable()
                .load(imageUrl)
                .into(object : CustomTarget<Drawable>() {
                    override fun onResourceReady(resource: Drawable, transition: Transition<in Drawable>?) {
                        if (altEnd <= text.length) {
                            resource.setBounds(0, 0, resource.intrinsicWidth, resource.intrinsicHeight)
                            val imageSpan = ImageSpan(resource, ImageSpan.ALIGN_BASELINE)
                            text.setSpan(imageSpan, altStart, altEnd, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
                            editText.text = text
                        }
                    }


                    override fun onLoadCleared(placeholder: Drawable?) {}
                })
        }
    }
}
