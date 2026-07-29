package com.e.lab4.presentation

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.text.SpannableStringBuilder
import android.text.TextWatcher
import android.view.Menu
import android.view.MenuItem
import android.widget.EditText
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import com.e.lab4.R
import com.e.lab4.presentation.redactors.ImageInjector
import com.e.lab4.presentation.viewModel.MainViewModel
import com.e.lab4.presentation.viewModel.MainViewModelFactory
import dagger.android.support.DaggerAppCompatActivity
import javax.inject.Inject

class MainActivity : DaggerAppCompatActivity() {

    @Inject
    lateinit var viewModelFactory: MainViewModelFactory
    private val viewModel: MainViewModel by viewModels { viewModelFactory }

    private lateinit var editText: EditText

    private lateinit var openFileLauncher: ActivityResultLauncher<Intent>
    private lateinit var saveFileLauncher: ActivityResultLauncher<Intent>

    private lateinit var textWatcher: TextWatcher

    private lateinit var imageInjector: ImageInjector

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editText = findViewById(R.id.editText)

        textWatcher = MarkdownTextWatcher(viewModel)
        editText.addTextChangedListener(textWatcher)

        imageInjector = ImageInjector(editText)

        viewModel.styledText.observe(this) { styledText ->
            val selectionStart = editText.selectionStart

            editText.removeTextChangedListener(textWatcher)

            editText.text.replace(0, editText.text.length, styledText)

            val spannableBuilder = SpannableStringBuilder(styledText)
            imageInjector.applyImageSpans(spannableBuilder)

            val newTextLength = styledText.length
            val safeStart = selectionStart.coerceAtMost(newTextLength)

            editText.setSelection(safeStart)
            editText.addTextChangedListener(textWatcher)
        }

        viewModel.fileContent.observe(this) { text ->
            editText.setText(text)
        }

        openFileLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK) {
                val uri = result.data?.data
                uri?.let {
                    readTextFromUri(it)
                }
            }
        }

        saveFileLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK) {
                result.data?.data?.let { uri ->
                    writeTextToUri(uri)
                }
            }
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_open -> {
                openFile()
                true
            }
            R.id.action_save -> {
                saveFile()
                true
            }
            R.id.action_download -> {
                promptForUrlAndDownload()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }


    private fun openFile() {
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
            addCategory(Intent.CATEGORY_OPENABLE)
            type = "text/*"
        }
        openFileLauncher.launch(intent)
    }

    private fun saveFile() {
        val intent = Intent(Intent.ACTION_CREATE_DOCUMENT).apply {
            addCategory(Intent.CATEGORY_OPENABLE)
            type = "text/*"
        }
        saveFileLauncher.launch(intent)
    }

    private fun readTextFromUri(uri: Uri) {
        viewModel.readFile(uri)
    }

    private fun writeTextToUri(uri: Uri) {
        val text = editText.text.toString()
        viewModel.saveFile(uri, text)
    }

    private fun promptForUrlAndDownload() {
        val editTextUrl = EditText(this)

        AlertDialog.Builder(this)
            .setTitle("Введите URL файла")
            .setView(editTextUrl)
            .setPositiveButton("Скачать") { _, _ ->
                val url = editTextUrl.text.toString()
                if (url.isNotBlank()) {
                    viewModel.readOuterFile(url)
                } else {
                    Toast.makeText(this, "URL не должен быть пустым", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Отмена", null)
            .show()
    }


}