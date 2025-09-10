// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.calls

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CallEndResponseTest {

    @Test
    fun create() {
        val callEndResponse = CallEndResponse.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val callEndResponse = CallEndResponse.builder().build()

        val roundtrippedCallEndResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(callEndResponse),
                jacksonTypeRef<CallEndResponse>(),
            )

        assertThat(roundtrippedCallEndResponse).isEqualTo(callEndResponse)
    }
}
