// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.completions

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.JsonValue
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CompletionCreateResponseTest {

    @Test
    fun create() {
        val completionCreateResponse =
            CompletionCreateResponse.builder()
                .response(
                    CompletionCreateResponse.Response.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .weaveCallId("weave_call_id")
                .build()

        assertThat(completionCreateResponse.response())
            .isEqualTo(
                CompletionCreateResponse.Response.builder()
                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                    .build()
            )
        assertThat(completionCreateResponse.weaveCallId()).contains("weave_call_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val completionCreateResponse =
            CompletionCreateResponse.builder()
                .response(
                    CompletionCreateResponse.Response.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .weaveCallId("weave_call_id")
                .build()

        val roundtrippedCompletionCreateResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(completionCreateResponse),
                jacksonTypeRef<CompletionCreateResponse>(),
            )

        assertThat(roundtrippedCompletionCreateResponse).isEqualTo(completionCreateResponse)
    }
}
