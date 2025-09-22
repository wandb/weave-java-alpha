// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.calls

import com.weave.api.core.http.Headers
import com.weave.api.models.AndOperation
import com.weave.api.models.LiteralOperation
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CallStreamQueryParamsTest {

    @Test
    fun create() {
        CallStreamQueryParams.builder()
            .accept("accept")
            .projectId("project_id")
            .addColumn("string")
            .addExpandColumn("inputs.self.message")
            .addExpandColumn("inputs.model.prompt")
            .filter(
                CallStreamQueryParams.Filter.builder()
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
            .includeCosts(true)
            .includeFeedback(true)
            .includeStorageSize(true)
            .includeTotalStorageSize(true)
            .limit(0L)
            .offset(0L)
            .query(
                CallStreamQueryParams.Query.builder()
                    .expr(
                        AndOperation.builder()
                            .addAnd(LiteralOperation.builder().literal("string").build())
                            .build()
                    )
                    .build()
            )
            .returnExpandedColumnValues(true)
            .addSortBy(
                CallStreamQueryParams.SortBy.builder()
                    .direction(CallStreamQueryParams.SortBy.Direction.ASC)
                    .field("field")
                    .build()
            )
            .build()
    }

    @Test
    fun headers() {
        val params =
            CallStreamQueryParams.builder()
                .accept("accept")
                .projectId("project_id")
                .addColumn("string")
                .addExpandColumn("inputs.self.message")
                .addExpandColumn("inputs.model.prompt")
                .filter(
                    CallStreamQueryParams.Filter.builder()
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
                .includeCosts(true)
                .includeFeedback(true)
                .includeStorageSize(true)
                .includeTotalStorageSize(true)
                .limit(0L)
                .offset(0L)
                .query(
                    CallStreamQueryParams.Query.builder()
                        .expr(
                            AndOperation.builder()
                                .addAnd(LiteralOperation.builder().literal("string").build())
                                .build()
                        )
                        .build()
                )
                .returnExpandedColumnValues(true)
                .addSortBy(
                    CallStreamQueryParams.SortBy.builder()
                        .direction(CallStreamQueryParams.SortBy.Direction.ASC)
                        .field("field")
                        .build()
                )
                .build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().put("accept", "accept").build())
    }

    @Test
    fun headersWithoutOptionalFields() {
        val params = CallStreamQueryParams.builder().projectId("project_id").build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
            CallStreamQueryParams.builder()
                .accept("accept")
                .projectId("project_id")
                .addColumn("string")
                .addExpandColumn("inputs.self.message")
                .addExpandColumn("inputs.model.prompt")
                .filter(
                    CallStreamQueryParams.Filter.builder()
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
                .includeCosts(true)
                .includeFeedback(true)
                .includeStorageSize(true)
                .includeTotalStorageSize(true)
                .limit(0L)
                .offset(0L)
                .query(
                    CallStreamQueryParams.Query.builder()
                        .expr(
                            AndOperation.builder()
                                .addAnd(LiteralOperation.builder().literal("string").build())
                                .build()
                        )
                        .build()
                )
                .returnExpandedColumnValues(true)
                .addSortBy(
                    CallStreamQueryParams.SortBy.builder()
                        .direction(CallStreamQueryParams.SortBy.Direction.ASC)
                        .field("field")
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.projectId()).isEqualTo("project_id")
        assertThat(body.columns().getOrNull()).containsExactly("string")
        assertThat(body.expandColumns().getOrNull())
            .containsExactly("inputs.self.message", "inputs.model.prompt")
        assertThat(body.filter())
            .contains(
                CallStreamQueryParams.Filter.builder()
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
        assertThat(body.includeCosts()).contains(true)
        assertThat(body.includeFeedback()).contains(true)
        assertThat(body.includeStorageSize()).contains(true)
        assertThat(body.includeTotalStorageSize()).contains(true)
        assertThat(body.limit()).contains(0L)
        assertThat(body.offset()).contains(0L)
        assertThat(body.query())
            .contains(
                CallStreamQueryParams.Query.builder()
                    .expr(
                        AndOperation.builder()
                            .addAnd(LiteralOperation.builder().literal("string").build())
                            .build()
                    )
                    .build()
            )
        assertThat(body.returnExpandedColumnValues()).contains(true)
        assertThat(body.sortBy().getOrNull())
            .containsExactly(
                CallStreamQueryParams.SortBy.builder()
                    .direction(CallStreamQueryParams.SortBy.Direction.ASC)
                    .field("field")
                    .build()
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = CallStreamQueryParams.builder().projectId("project_id").build()

        val body = params._body()

        assertThat(body.projectId()).isEqualTo("project_id")
    }
}
