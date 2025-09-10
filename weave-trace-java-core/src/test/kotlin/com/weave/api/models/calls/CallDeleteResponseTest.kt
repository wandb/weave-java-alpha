// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.calls

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CallDeleteResponseTest {

    @Test
    fun create() {
        val callDeleteResponse = CallDeleteResponse.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val callDeleteResponse = CallDeleteResponse.builder().build()

        val roundtrippedCallDeleteResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(callDeleteResponse),
                jacksonTypeRef<CallDeleteResponse>(),
            )

        assertThat(roundtrippedCallDeleteResponse).isEqualTo(callDeleteResponse)
    }
}
