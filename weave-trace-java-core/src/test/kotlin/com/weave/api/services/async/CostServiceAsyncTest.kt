// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.async

import com.weave.api.TestServerExtension
import com.weave.api.client.okhttp.WeaveTraceOkHttpClientAsync
import com.weave.api.core.JsonValue
import com.weave.api.models.AndOperation
import com.weave.api.models.LiteralOperation
import com.weave.api.models.costs.CostCreateParams
import com.weave.api.models.costs.CostPurgeParams
import com.weave.api.models.costs.CostQueryParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class CostServiceAsyncTest {

    @Test
    fun create() {
        val client =
            WeaveTraceOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val costServiceAsync = client.costs()

        val costFuture =
            costServiceAsync.create(
                CostCreateParams.builder()
                    .costs(
                        CostCreateParams.Costs.builder()
                            .putAdditionalProperty(
                                "foo",
                                JsonValue.from(
                                    mapOf(
                                        "completion_token_cost" to 0,
                                        "prompt_token_cost" to 0,
                                        "completion_token_cost_unit" to
                                            "completion_token_cost_unit",
                                        "effective_date" to "2019-12-27T18:11:19.117Z",
                                        "prompt_token_cost_unit" to "prompt_token_cost_unit",
                                        "provider_id" to "provider_id",
                                    )
                                ),
                            )
                            .build()
                    )
                    .projectId("entity/project")
                    .wbUserId("wb_user_id")
                    .build()
            )

        val cost = costFuture.get()
        cost.validate()
    }

    @Test
    fun purge() {
        val client =
            WeaveTraceOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val costServiceAsync = client.costs()

        val responseFuture =
            costServiceAsync.purge(
                CostPurgeParams.builder()
                    .projectId("entity/project")
                    .query(
                        CostPurgeParams.Query.builder()
                            .expr(
                                AndOperation.builder()
                                    .addAnd(LiteralOperation.builder().literal("string").build())
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Test
    fun query() {
        val client =
            WeaveTraceOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val costServiceAsync = client.costs()

        val responseFuture =
            costServiceAsync.query(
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
            )

        val response = responseFuture.get()
        response.validate()
    }
}
