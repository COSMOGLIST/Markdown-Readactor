package com.e.lab4.data.repositories

import android.content.Context
import android.net.Uri
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.HttpURLConnection
import java.net.URL
import javax.inject.Inject

class FileRepositoryImpl @Inject constructor(private val context: Context): FileRepository {
    override fun readTextFromUri(uri: Uri) : String {
        return context.contentResolver.openInputStream(uri)?.use {
            it.bufferedReader().readText()
        } ?: ""
    }

    override fun writeTextToUri(uri: Uri, text: String) {
        context.contentResolver.openOutputStream(uri)?.use {
            it.write(text.toByteArray())
        }
    }

    override suspend fun downloadTextFromUrl(urlString: String): String = withContext(Dispatchers.IO) {
        try {
            val url = URL(urlString)
            val connection = url.openConnection() as HttpURLConnection
            connection.connectTimeout = 5000
            connection.readTimeout = 5000
            connection.requestMethod = "GET"
            connection.connect()

            if (connection.responseCode == HttpURLConnection.HTTP_OK) {
                connection.inputStream.use {
                    it.bufferedReader().readText()
                }
            } else {
                ""
            }
        } catch (e: Exception) {
            e.printStackTrace()
            ""
        }
    }

}