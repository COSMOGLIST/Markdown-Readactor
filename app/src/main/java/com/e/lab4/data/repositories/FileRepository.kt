package com.e.lab4.data.repositories

import android.net.Uri

interface FileRepository {
    fun readTextFromUri(uri: Uri) : String
    fun writeTextToUri(uri: Uri, text: String)
    suspend fun downloadTextFromUrl(urlString: String): String
}