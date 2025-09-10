// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.calls

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CallUpsertBatchResponseTest {

    @Test
    fun create() {
        val callUpsertBatchResponse =
            CallUpsertBatchResponse.builder()
                .addRe(
                    CallUpsertBatchResponse.Re.CallStartRes.builder()
                        .id("id")
                        .traceId("trace_id")
                        .build()
                )
                .build()

        assertThat(callUpsertBatchResponse.res())
            .containsExactly(
                CallUpsertBatchResponse.Re.ofCallStartRes(
                    CallUpsertBatchResponse.Re.CallStartRes.builder()
                        .id("id")
                        .traceId("trace_id")
                        .build()
                )
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val callUpsertBatchResponse =
            CallUpsertBatchResponse.builder()
                .addRe(
                    CallUpsertBatchResponse.Re.CallStartRes.builder()
                        .id("id")
                        .traceId("trace_id")
                        .build()
                )
                .build()

        val roundtrippedCallUpsertBatchResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(callUpsertBatchResponse),
                jacksonTypeRef<CallUpsertBatchResponse>(),
            )

        assertThat(roundtrippedCallUpsertBatchResponse).isEqualTo(callUpsertBatchResponse)
    }
}
