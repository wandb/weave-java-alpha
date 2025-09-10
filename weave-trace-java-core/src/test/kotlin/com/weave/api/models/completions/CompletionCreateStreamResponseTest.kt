// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.completions

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CompletionCreateStreamResponseTest {

    @Test
    fun create() {
        val completionCreateStreamResponse = CompletionCreateStreamResponse.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val completionCreateStreamResponse = CompletionCreateStreamResponse.builder().build()

        val roundtrippedCompletionCreateStreamResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(completionCreateStreamResponse),
                jacksonTypeRef<CompletionCreateStreamResponse>(),
            )

        assertThat(roundtrippedCompletionCreateStreamResponse)
            .isEqualTo(completionCreateStreamResponse)
    }
}
