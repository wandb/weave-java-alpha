// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.calls

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CallStartResponseTest {

    @Test
    fun create() {
        val callStartResponse = CallStartResponse.builder().id("id").traceId("trace_id").build()

        assertThat(callStartResponse.id()).isEqualTo("id")
        assertThat(callStartResponse.traceId()).isEqualTo("trace_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val callStartResponse = CallStartResponse.builder().id("id").traceId("trace_id").build()

        val roundtrippedCallStartResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(callStartResponse),
                jacksonTypeRef<CallStartResponse>(),
            )

        assertThat(roundtrippedCallStartResponse).isEqualTo(callStartResponse)
    }
}
