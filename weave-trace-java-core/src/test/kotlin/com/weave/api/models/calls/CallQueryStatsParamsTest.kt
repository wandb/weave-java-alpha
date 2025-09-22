// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.calls

import com.weave.api.models.AndOperation
import com.weave.api.models.LiteralOperation
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CallQueryStatsParamsTest {

    @Test
    fun create() {
        CallQueryStatsParams.builder()
            .projectId("project_id")
            .addExpandColumn("inputs.self.message")
            .addExpandColumn("inputs.model.prompt")
            .filter(
                CallQueryStatsParams.Filter.builder()
                    .addCallId("string")
                    .addInputRef("string")
                    .addOpName("string")
                    .addOutputRef("string")
                    .addParentId("string")
                    .addThreadId("string")
                    .addTraceId("string")
                    .traceRootsOnly(true)
                    .addTurnId("string")
                    .addWbRunId("string")
                    .addWbUserId("string")
                    .build()
            )
            .includeTotalStorageSize(true)
            .limit(0L)
            .query(
                CallQueryStatsParams.Query.builder()
                    .expr(
                        AndOperation.builder()
                            .addAnd(LiteralOperation.builder().literal("string").build())
                            .build()
                    )
                    .build()
            )
            .build()
    }

    @Test
    fun body() {
        val params =
            CallQueryStatsParams.builder()
                .projectId("project_id")
                .addExpandColumn("inputs.self.message")
                .addExpandColumn("inputs.model.prompt")
                .filter(
                    CallQueryStatsParams.Filter.builder()
                        .addCallId("string")
                        .addInputRef("string")
                        .addOpName("string")
                        .addOutputRef("string")
                        .addParentId("string")
                        .addThreadId("string")
                        .addTraceId("string")
                        .traceRootsOnly(true)
                        .addTurnId("string")
                        .addWbRunId("string")
                        .addWbUserId("string")
                        .build()
                )
                .includeTotalStorageSize(true)
                .limit(0L)
                .query(
                    CallQueryStatsParams.Query.builder()
                        .expr(
                            AndOperation.builder()
                                .addAnd(LiteralOperation.builder().literal("string").build())
                                .build()
                        )
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.projectId()).isEqualTo("project_id")
        assertThat(body.expandColumns().getOrNull())
            .containsExactly("inputs.self.message", "inputs.model.prompt")
        assertThat(body.filter())
            .contains(
                CallQueryStatsParams.Filter.builder()
                    .addCallId("string")
                    .addInputRef("string")
                    .addOpName("string")
                    .addOutputRef("string")
                    .addParentId("string")
                    .addThreadId("string")
                    .addTraceId("string")
                    .traceRootsOnly(true)
                    .addTurnId("string")
                    .addWbRunId("string")
                    .addWbUserId("string")
                    .build()
            )
        assertThat(body.includeTotalStorageSize()).contains(true)
        assertThat(body.limit()).contains(0L)
        assertThat(body.query())
            .contains(
                CallQueryStatsParams.Query.builder()
                    .expr(
                        AndOperation.builder()
                            .addAnd(LiteralOperation.builder().literal("string").build())
                            .build()
                    )
                    .build()
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = CallQueryStatsParams.builder().projectId("project_id").build()

        val body = params._body()

        assertThat(body.projectId()).isEqualTo("project_id")
    }
}
