// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.costs

import com.weave.api.core.JsonValue
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CostCreateParamsTest {

    @Test
    fun create() {
        CostCreateParams.builder()
            .costs(
                CostCreateParams.Costs.builder()
                    .putAdditionalProperty(
                        "foo",
                        JsonValue.from(
                            mapOf(
                                "completion_token_cost" to 0,
                                "prompt_token_cost" to 0,
                                "completion_token_cost_unit" to "completion_token_cost_unit",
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
    }

    @Test
    fun body() {
        val params =
            CostCreateParams.builder()
                .costs(
                    CostCreateParams.Costs.builder()
                        .putAdditionalProperty(
                            "foo",
                            JsonValue.from(
                                mapOf(
                                    "completion_token_cost" to 0,
                                    "prompt_token_cost" to 0,
                                    "completion_token_cost_unit" to "completion_token_cost_unit",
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

        val body = params._body()

        assertThat(body.costs())
            .isEqualTo(
                CostCreateParams.Costs.builder()
                    .putAdditionalProperty(
                        "foo",
                        JsonValue.from(
                            mapOf(
                                "completion_token_cost" to 0,
                                "prompt_token_cost" to 0,
                                "completion_token_cost_unit" to "completion_token_cost_unit",
                                "effective_date" to "2019-12-27T18:11:19.117Z",
                                "prompt_token_cost_unit" to "prompt_token_cost_unit",
                                "provider_id" to "provider_id",
                            )
                        ),
                    )
                    .build()
            )
        assertThat(body.projectId()).isEqualTo("entity/project")
        assertThat(body.wbUserId()).contains("wb_user_id")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            CostCreateParams.builder()
                .costs(
                    CostCreateParams.Costs.builder()
                        .putAdditionalProperty(
                            "foo",
                            JsonValue.from(
                                mapOf("completion_token_cost" to 0, "prompt_token_cost" to 0)
                            ),
                        )
                        .build()
                )
                .projectId("entity/project")
                .build()

        val body = params._body()

        assertThat(body.costs())
            .isEqualTo(
                CostCreateParams.Costs.builder()
                    .putAdditionalProperty(
                        "foo",
                        JsonValue.from(
                            mapOf("completion_token_cost" to 0, "prompt_token_cost" to 0)
                        ),
                    )
                    .build()
            )
        assertThat(body.projectId()).isEqualTo("entity/project")
    }
}
