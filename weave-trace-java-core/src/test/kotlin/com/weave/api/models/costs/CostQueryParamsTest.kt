// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.costs

import com.weave.api.models.AndOperation
import com.weave.api.models.LiteralOperation
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CostQueryParamsTest {

    @Test
    fun create() {
        CostQueryParams.builder()
            .projectId("entity/project")
            .fields(
                listOf(
                    "id",
                    "llm_id",
                    "prompt_token_cost",
                    "completion_token_cost",
                    "prompt_token_cost_unit",
                    "completion_token_cost_unit",
                    "effective_date",
                    "provider_id",
                )
            )
            .limit(10L)
            .offset(0L)
            .query(
                CostQueryParams.Query.builder()
                    .expr(
                        AndOperation.builder()
                            .addAnd(LiteralOperation.builder().literal("string").build())
                            .build()
                    )
                    .build()
            )
            .addSortBy(
                CostQueryParams.SortBy.builder()
                    .direction(CostQueryParams.SortBy.Direction.ASC)
                    .field("field")
                    .build()
            )
            .build()
    }

    @Test
    fun body() {
        val params =
            CostQueryParams.builder()
                .projectId("entity/project")
                .fields(
                    listOf(
                        "id",
                        "llm_id",
                        "prompt_token_cost",
                        "completion_token_cost",
                        "prompt_token_cost_unit",
                        "completion_token_cost_unit",
                        "effective_date",
                        "provider_id",
                    )
                )
                .limit(10L)
                .offset(0L)
                .query(
                    CostQueryParams.Query.builder()
                        .expr(
                            AndOperation.builder()
                                .addAnd(LiteralOperation.builder().literal("string").build())
                                .build()
                        )
                        .build()
                )
                .addSortBy(
                    CostQueryParams.SortBy.builder()
                        .direction(CostQueryParams.SortBy.Direction.ASC)
                        .field("field")
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.projectId()).isEqualTo("entity/project")
        assertThat(body.fields().getOrNull())
            .containsExactly(
                "id",
                "llm_id",
                "prompt_token_cost",
                "completion_token_cost",
                "prompt_token_cost_unit",
                "completion_token_cost_unit",
                "effective_date",
                "provider_id",
            )
        assertThat(body.limit()).contains(10L)
        assertThat(body.offset()).contains(0L)
        assertThat(body.query())
            .contains(
                CostQueryParams.Query.builder()
                    .expr(
                        AndOperation.builder()
                            .addAnd(LiteralOperation.builder().literal("string").build())
                            .build()
                    )
                    .build()
            )
        assertThat(body.sortBy().getOrNull())
            .containsExactly(
                CostQueryParams.SortBy.builder()
                    .direction(CostQueryParams.SortBy.Direction.ASC)
                    .field("field")
                    .build()
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = CostQueryParams.builder().projectId("entity/project").build()

        val body = params._body()

        assertThat(body.projectId()).isEqualTo("entity/project")
    }
}
