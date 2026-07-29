package com.e.lab4.presentation.viewModel

import android.app.Application
import android.net.Uri
import android.text.SpannableString
import android.widget.Toast
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.e.lab4.data.repositories.FileRepository
import com.e.lab4.presentation.handlers.Handler
import kotlinx.coroutines.launch
import javax.inject.Inject

class MainViewModel : AndroidViewModel {

    @Inject
    constructor(
        application: Application,
        repository: FileRepository,
        handlerChain: Handler
    ) : super(application) {
        this.repository = repository
        this._handlers = handlerChain
    }

    private val repository: FileRepository

    private val _fileContent = MutableLiveData<String>()
    val fileContent: LiveData<String> = _fileContent

    private val _styledText = MutableLiveData<SpannableString>()
    val styledText: LiveData<SpannableString> = _styledText

    private val _handlers: Handler

    fun readFile(uri: Uri) {
        val text = repository.readTextFromUri(uri)
        _fileContent.value = text
    }

    fun readOuterFile(string: String) {
        viewModelScope.launch {
            val text = repository.downloadTextFromUrl(string)
            _fileContent.postValue(text)
        }
    }

    fun saveFile(uri: Uri, text: String) {
        repository.writeTextToUri(uri, text)
        Toast.makeText(getApplication(), "Файл сохранён", Toast.LENGTH_SHORT).show()
    }

    fun onTextChanged(input: String) {
        _styledText.postValue(_handlers.handle(SpannableString(input)))
    }
}