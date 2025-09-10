// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.calls

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CallUpdateResponseTest {

    @Test
    fun create() {
        val callUpdateResponse = CallUpdateResponse.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val callUpdateResponse = CallUpdateResponse.builder().build()

        val roundtrippedCallUpdateResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(callUpdateResponse),
                jacksonTypeRef<CallUpdateResponse>(),
            )

        assertThat(roundtrippedCallUpdateResponse).isEqualTo(callUpdateResponse)
    }
}
