// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.calls

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CallQueryStatsResponseTest {

    @Test
    fun create() {
        val callQueryStatsResponse =
            CallQueryStatsResponse.builder().count(0L).totalStorageSizeBytes(0L).build()

        assertThat(callQueryStatsResponse.count()).isEqualTo(0L)
        assertThat(callQueryStatsResponse.totalStorageSizeBytes()).contains(0L)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val callQueryStatsResponse =
            CallQueryStatsResponse.builder().count(0L).totalStorageSizeBytes(0L).build()

        val roundtrippedCallQueryStatsResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(callQueryStatsResponse),
                jacksonTypeRef<CallQueryStatsResponse>(),
            )

        assertThat(roundtrippedCallQueryStatsResponse).isEqualTo(callQueryStatsResponse)
    }
}
