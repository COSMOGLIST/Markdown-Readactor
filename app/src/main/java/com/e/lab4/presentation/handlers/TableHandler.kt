package com.e.lab4.presentation.handlers

import android.graphics.Color
import android.graphics.Paint
import android.text.SpannableString
import android.text.SpannableStringBuilder
import android.text.Spanned
import com.e.lab4.presentation.redactors.TableCellSpan
import com.e.lab4.presentation.redactors.ZeroHeightSpan
import com.e.lab4.presentation.redactors.ZeroWidthSpan

class TableHandler(nextHandler: Handler?) : Handler(nextHandler) {
    override fun handle(text: SpannableString): SpannableString {
        val spannableBuilder = SpannableStringBuilder(text)

        val tableRegex = Regex(
            pattern = """(?m)(^\|.*\|\n)+(^\|(?:\s*:?-+:?\s*\|)+\s*\n)((^\|.*\|\n?)*)""",
            options = setOf(RegexOption.MULTILINE)
        )

        val paint = Paint().apply {
            color = Color.BLACK
            textSize = 42f
            isAntiAlias = true
        }

        tableRegex.findAll(text).toList().asReversed().forEach { match ->
            val headerBlock = match.groupValues[1]
            val dataBlock = match.groupValues[3]

            val headerLines = headerBlock.trimEnd().lines()
            val dataLines = dataBlock.trimEnd().lines()

            val allLines = headerLines + dataLines

            if (allLines.isEmpty()) return@forEach

            val allRows = allLines.map {
                it.split("|").filter { cell -> cell.isNotBlank() }.map { cell -> cell.trim() }
            }

            val columnCount = allRows.maxOf { it.size }
            val columnWidths = FloatArray(columnCount) { 0f }

            allRows.forEach { row ->
                row.forEachIndexed { index, cellText ->
                    val cellWidth = paint.measureText(cellText) + 32f
                    if (cellWidth > columnWidths[index]) {
                        columnWidths[index] = cellWidth
                    }
                }
            }

            allLines.forEach { line ->
                val lineStart = text.indexOf(line)
                var cursor = lineStart

                val cells = line.split("|")
                var cellIndex = -1

                cells.forEach { cell ->
                    val cellText = cell.trim()
                    val cellLength = cell.length

                    if (cursor > 0 && text.getOrNull(cursor - 1) == '|') {
                        spannableBuilder.setSpan(
                            ZeroWidthSpan(),
                            cursor - 1,
                            cursor,
                            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
                        )
                    }

                    if (cell.isNotBlank()) {
                        cellIndex++
                        val spanEnd = cursor + cellLength

                        spannableBuilder.setSpan(
                            TableCellSpan(cellText, columnWidths[cellIndex], paint),
                            cursor,
                            spanEnd,
                            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
                        )
                    }
                    cursor += cellLength + 1
                }
            }

            val dividerStart = text.indexOf(match.groupValues[2])
            val dividerEnd = dividerStart + match.groupValues[2].length
            spannableBuilder.setSpan(
                ZeroHeightSpan(),
                dividerStart,
                dividerEnd,
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
            )
            spannableBuilder.setSpan(
                ZeroWidthSpan(),
                dividerStart,
                dividerEnd,
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
            )
        }

        return handleNext(SpannableString(spannableBuilder))
    }
}

