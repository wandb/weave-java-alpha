@file:JvmName("JsonlHandler")

package com.weave.api.core.handlers

import com.fasterxml.jackson.databind.json.JsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.http.HttpResponse.Handler
import com.weave.api.core.http.StreamResponse
import com.weave.api.errors.WeaveTraceException

@JvmSynthetic
internal inline fun <reified T> jsonlHandler(jsonMapper: JsonMapper): Handler<StreamResponse<T>> =
    streamHandler { _, lines ->
        for (line in lines) {
            val value =
                try {
                    jsonMapper.readValue(line, jacksonTypeRef<T>())
                } catch (e: Exception) {
                    throw WeaveTraceException("Error reading response", e)
                }
            yield(value)
        }
    }
