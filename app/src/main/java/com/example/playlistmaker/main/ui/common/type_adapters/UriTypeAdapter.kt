package com.example.playlistmaker.main.ui.common.type_adapters

import android.net.Uri
import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import com.google.gson.JsonPrimitive
import com.google.gson.JsonSerializationContext
import com.google.gson.JsonSerializer
import java.lang.reflect.Type

class UriTypeAdapter : JsonSerializer<Uri>, JsonDeserializer<Uri> {

    override fun serialize(
        src: Uri?,
        typeOfSrc: Type?,
        context: JsonSerializationContext?
    ): JsonElement {
        return JsonPrimitive(src.toString())
    }

    override fun deserialize(
        json: JsonElement?,
        typeOfT: Type?,
        context: JsonDeserializationContext?
    ): Uri? {
        val uriString = json?.asString
        return if (uriString.isNullOrEmpty() || uriString == "null") {
            null
        } else {
            Uri.parse(uriString)
        }
    }
}