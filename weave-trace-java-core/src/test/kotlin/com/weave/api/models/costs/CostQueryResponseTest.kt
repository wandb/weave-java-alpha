// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.costs

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CostQueryResponseTest {

    @Test
    fun create() {
        val costQueryResponse =
            CostQueryResponse.builder()
                .addResult(
                    CostQueryResponse.Result.builder()
                        .id("2341-asdf-asdf")
                        .completionTokenCost(1.0)
                        .completionTokenCostUnit("USD")
                        .effectiveDate(OffsetDateTime.parse("2024-01-01T00:00:00Z"))
                        .llmId("gpt4")
                        .promptTokenCost(1.0)
                        .promptTokenCostUnit("USD")
                        .providerId("openai")
                        .build()
                )
                .build()

        assertThat(costQueryResponse.results())
            .containsExactly(
                CostQueryResponse.Result.builder()
                    .id("2341-asdf-asdf")
                    .completionTokenCost(1.0)
                    .completionTokenCostUnit("USD")
                    .effectiveDate(OffsetDateTime.parse("2024-01-01T00:00:00Z"))
                    .llmId("gpt4")
                    .promptTokenCost(1.0)
                    .promptTokenCostUnit("USD")
                    .providerId("openai")
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val costQueryResponse =
            CostQueryResponse.builder()
                .addResult(
                    CostQueryResponse.Result.builder()
                        .id("2341-asdf-asdf")
                        .completionTokenCost(1.0)
                        .completionTokenCostUnit("USD")
                        .effectiveDate(OffsetDateTime.parse("2024-01-01T00:00:00Z"))
                        .llmId("gpt4")
                        .promptTokenCost(1.0)
                        .promptTokenCostUnit("USD")
                        .providerId("openai")
                        .build()
                )
                .build()

        val roundtrippedCostQueryResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(costQueryResponse),
                jacksonTypeRef<CostQueryResponse>(),
            )

        assertThat(roundtrippedCostQueryResponse).isEqualTo(costQueryResponse)
    }
}
