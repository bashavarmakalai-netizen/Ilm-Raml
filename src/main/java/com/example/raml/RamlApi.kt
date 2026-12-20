package com.example.raml

import com.example.raml.BuildConfig
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.TimeUnit

/** Android client for the secure server-side interpretation endpoint. */
object RamlApi {
    private val client = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(90, TimeUnit.SECONDS)
        .build()
    private val jsonType = "application/json; charset=utf-8".toMediaType()

    fun interpret(question: String, language: String, figures: List<Int>): String {
        require(question.length >= 3) { "Please enter a question of at least three characters." }
        require(figures.size == 16 && figures.all { it in 0..15 }) { "The chart must contain sixteen valid figures." }
        val base = BuildConfig.RAML_API_BASE_URL.trimEnd('/')
        require(base != "https://YOUR_BACKEND_HOST" &&
            (base.startsWith("https://") || base.startsWith("http://10.0.2.2"))) {
            "Set RAML_API_BASE_URL to your deployed HTTPS backend URL in Gradle properties."
        }
        val payload = JSONObject()
            .put("question", question)
            .put("language", language)
            .put("figures", JSONArray(figures))
            .put("evidence_notes", JSONArray())
        val request = Request.Builder()
            .url("$base/v1/interpret")
            .post(payload.toString().toRequestBody(jsonType))
            .build()
        client.newCall(request).execute().use { response ->
            val body = response.body?.string().orEmpty()
            if (!response.isSuccessful) {
                val detail = runCatching { JSONObject(body).optString("detail") }.getOrNull()
                throw IllegalStateException(detail?.takeIf { it.isNotBlank() } ?: "AI backend returned HTTP ${response.code}.")
            }
            return JSONObject(body).optString("interpretation")
                .takeIf { it.isNotBlank() } ?: throw IllegalStateException("AI backend returned an empty interpretation.")
        }
    }
}
