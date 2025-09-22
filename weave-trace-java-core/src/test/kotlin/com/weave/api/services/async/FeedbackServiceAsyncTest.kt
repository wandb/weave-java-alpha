// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.async

import com.weave.api.TestServerExtension
import com.weave.api.client.okhttp.WeaveTraceOkHttpClientAsync
import com.weave.api.core.JsonValue
import com.weave.api.models.AndOperation
import com.weave.api.models.LiteralOperation
import com.weave.api.models.feedback.FeedbackCreateParams
import com.weave.api.models.feedback.FeedbackPurgeParams
import com.weave.api.models.feedback.FeedbackQueryParams
import com.weave.api.models.feedback.FeedbackReplaceParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class FeedbackServiceAsyncTest {

    @Test
    fun create() {
        val client =
            WeaveTraceOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val feedbackServiceAsync = client.feedback()

        val feedbackFuture =
            feedbackServiceAsync.create(
                FeedbackCreateParams.builder()
                    .feedbackType("custom")
                    .payload(
                        FeedbackCreateParams.Payload.builder()
                            .putAdditionalProperty("key", JsonValue.from("bar"))
                            .build()
                    )
                    .projectId("entity/project")
                    .weaveRef("weave:///entity/project/object/name:digest")
                    .id("018f1f2a-9c2b-7d3e-b5a1-8c9d2e4f6a7b")
                    .annotationRef("weave:///entity/project/object/name:digest")
                    .callRef("weave:///entity/project/call/call_id")
                    .creator("Jane Smith")
                    .runnableRef("weave:///entity/project/op/name:digest")
                    .triggerRef("weave:///entity/project/object/name:digest")
                    .wbUserId("wb_user_id")
                    .build()
            )

        val feedback = feedbackFuture.get()
        feedback.validate()
    }

    @Test
    fun purge() {
        val client =
            WeaveTraceOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val feedbackServiceAsync = client.feedback()

        val responseFuture =
            feedbackServiceAsync.purge(
                FeedbackPurgeParams.builder()
                    .projectId("entity/project")
                    .query(
                        FeedbackPurgeParams.Query.builder()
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
        val feedbackServiceAsync = client.feedback()

        val responseFuture =
            feedbackServiceAsync.query(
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
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Test
    fun replace() {
        val client =
            WeaveTraceOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val feedbackServiceAsync = client.feedback()

        val responseFuture =
            feedbackServiceAsync.replace(
                FeedbackReplaceParams.builder()
                    .feedbackId("feedback_id")
                    .feedbackType("custom")
                    .payload(
                        FeedbackReplaceParams.Payload.builder()
                            .putAdditionalProperty("key", JsonValue.from("bar"))
                            .build()
                    )
                    .projectId("entity/project")
                    .weaveRef("weave:///entity/project/object/name:digest")
                    .id("018f1f2a-9c2b-7d3e-b5a1-8c9d2e4f6a7b")
                    .annotationRef("weave:///entity/project/object/name:digest")
                    .callRef("weave:///entity/project/call/call_id")
                    .creator("Jane Smith")
                    .runnableRef("weave:///entity/project/op/name:digest")
                    .triggerRef("weave:///entity/project/object/name:digest")
                    .wbUserId("wb_user_id")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }
}
