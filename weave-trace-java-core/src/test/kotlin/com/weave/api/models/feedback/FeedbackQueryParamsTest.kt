// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.feedback

import com.weave.api.models.AndOperation
import com.weave.api.models.LiteralOperation
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class FeedbackQueryParamsTest {

    @Test
    fun create() {
        FeedbackQueryParams.builder()
            .projectId("entity/project")
            .fields(listOf("id", "feedback_type", "payload.note"))
            .limit(10L)
            .offset(0L)
            .query(
                FeedbackQueryParams.Query.builder()
                    .expr(
                        AndOperation.builder()
                            .addAnd(LiteralOperation.builder().literal("string").build())
                            .build()
                    )
                    .build()
            )
            .addSortBy(
                FeedbackQueryParams.SortBy.builder()
                    .direction(FeedbackQueryParams.SortBy.Direction.ASC)
                    .field("field")
                    .build()
            )
            .build()
    }

    @Test
    fun body() {
        val params =
            FeedbackQueryParams.builder()
                .projectId("entity/project")
                .fields(listOf("id", "feedback_type", "payload.note"))
                .limit(10L)
                .offset(0L)
                .query(
                    FeedbackQueryParams.Query.builder()
                        .expr(
                            AndOperation.builder()
                                .addAnd(LiteralOperation.builder().literal("string").build())
                                .build()
                        )
                        .build()
                )
                .addSortBy(
                    FeedbackQueryParams.SortBy.builder()
                        .direction(FeedbackQueryParams.SortBy.Direction.ASC)
                        .field("field")
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.projectId()).isEqualTo("entity/project")
        assertThat(body.fields().getOrNull()).containsExactly("id", "feedback_type", "payload.note")
        assertThat(body.limit()).contains(10L)
        assertThat(body.offset()).contains(0L)
        assertThat(body.query())
            .contains(
                FeedbackQueryParams.Query.builder()
                    .expr(
                        AndOperation.builder()
                            .addAnd(LiteralOperation.builder().literal("string").build())
                            .build()
                    )
                    .build()
            )
        assertThat(body.sortBy().getOrNull())
            .containsExactly(
                FeedbackQueryParams.SortBy.builder()
                    .direction(FeedbackQueryParams.SortBy.Direction.ASC)
                    .field("field")
                    .build()
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = FeedbackQueryParams.builder().projectId("entity/project").build()

        val body = params._body()

        assertThat(body.projectId()).isEqualTo("entity/project")
    }
}
