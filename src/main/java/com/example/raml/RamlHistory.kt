package com.example.raml

import android.content.Context
import org.json.JSONArray

/** Small private on-device history store backed by app-private SharedPreferences. */
object RamlHistory {
    private const val PREFS = "ilm_raml_history"
    private const val KEY_ENTRIES = "entries"
    private const val MAX_ENTRIES = 100

    fun load(context: Context): List<String> {
        val raw = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(KEY_ENTRIES, "[]") ?: "[]"
        return runCatching {
            val array = JSONArray(raw)
            (0 until array.length()).mapNotNull { array.optString(it).takeIf(String::isNotBlank) }
        }.getOrDefault(emptyList())
    }

    fun save(context: Context, entry: String) {
        require(entry.isNotBlank())
        val updated = (listOf(entry) + load(context)).take(MAX_ENTRIES)
        val array = JSONArray().apply { updated.forEach { array.put(it) } }
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
            .putString(KEY_ENTRIES, array.toString()).apply()
    }

    fun clear(context: Context) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().remove(KEY_ENTRIES).apply()
    }
}
