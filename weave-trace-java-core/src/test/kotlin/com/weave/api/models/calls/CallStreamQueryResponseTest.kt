// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.calls

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CallStreamQueryResponseTest {

    @Test
    fun create() {
        val callStreamQueryResponse = CallStreamQueryResponse.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val callStreamQueryResponse = CallStreamQueryResponse.builder().build()

        val roundtrippedCallStreamQueryResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(callStreamQueryResponse),
                jacksonTypeRef<CallStreamQueryResponse>(),
            )

        assertThat(roundtrippedCallStreamQueryResponse).isEqualTo(callStreamQueryResponse)
    }
}
