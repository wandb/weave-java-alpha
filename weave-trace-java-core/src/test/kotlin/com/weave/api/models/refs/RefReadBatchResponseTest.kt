// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.refs

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.JsonValue
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RefReadBatchResponseTest {

    @Test
    fun create() {
        val refReadBatchResponse =
            RefReadBatchResponse.builder().addVal(JsonValue.from(mapOf<String, Any>())).build()

        assertThat(refReadBatchResponse.vals())
            .containsExactly(JsonValue.from(mapOf<String, Any>()))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val refReadBatchResponse =
            RefReadBatchResponse.builder().addVal(JsonValue.from(mapOf<String, Any>())).build()

        val roundtrippedRefReadBatchResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(refReadBatchResponse),
                jacksonTypeRef<RefReadBatchResponse>(),
            )

        assertThat(roundtrippedRefReadBatchResponse).isEqualTo(refReadBatchResponse)
    }
}
