// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.threads

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ThreadStreamQueryResponseTest {

    @Test
    fun create() {
        val threadStreamQueryResponse = ThreadStreamQueryResponse.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val threadStreamQueryResponse = ThreadStreamQueryResponse.builder().build()

        val roundtrippedThreadStreamQueryResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(threadStreamQueryResponse),
                jacksonTypeRef<ThreadStreamQueryResponse>(),
            )

        assertThat(roundtrippedThreadStreamQueryResponse).isEqualTo(threadStreamQueryResponse)
    }
}
