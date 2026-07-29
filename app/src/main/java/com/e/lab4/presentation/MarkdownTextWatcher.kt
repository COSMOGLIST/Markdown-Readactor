package com.e.lab4.presentation

import android.text.Editable
import android.text.TextWatcher
import com.e.lab4.presentation.viewModel.MainViewModel

class MarkdownTextWatcher(private val viewModel: MainViewModel) : TextWatcher {
    override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
    override fun afterTextChanged(s: Editable?) {}
    override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
        viewModel.onTextChanged(s.toString())
    }
}