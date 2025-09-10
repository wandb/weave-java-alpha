// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.costs

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.JsonValue
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CostCreateResponseTest {

    @Test
    fun create() {
        val costCreateResponse =
            CostCreateResponse.builder()
                .addId(
                    listOf(
                        JsonValue.from(mapOf<String, Any>()),
                        JsonValue.from(mapOf<String, Any>()),
                    )
                )
                .build()

        assertThat(costCreateResponse.ids())
            .containsExactly(
                listOf(JsonValue.from(mapOf<String, Any>()), JsonValue.from(mapOf<String, Any>()))
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val costCreateResponse =
            CostCreateResponse.builder()
                .addId(
                    listOf(
                        JsonValue.from(mapOf<String, Any>()),
                        JsonValue.from(mapOf<String, Any>()),
                    )
                )
                .build()

        val roundtrippedCostCreateResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(costCreateResponse),
                jacksonTypeRef<CostCreateResponse>(),
            )

        assertThat(roundtrippedCostCreateResponse).isEqualTo(costCreateResponse)
    }
}
