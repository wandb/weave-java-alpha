// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.costs

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CostPurgeResponseTest {

    @Test
    fun create() {
        val costPurgeResponse = CostPurgeResponse.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val costPurgeResponse = CostPurgeResponse.builder().build()

        val roundtrippedCostPurgeResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(costPurgeResponse),
                jacksonTypeRef<CostPurgeResponse>(),
            )

        assertThat(roundtrippedCostPurgeResponse).isEqualTo(costPurgeResponse)
    }
}
