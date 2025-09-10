// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.feedback

import com.weave.api.core.JsonValue
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class FeedbackReplaceParamsTest {

    @Test
    fun create() {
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
    }

    @Test
    fun body() {
        val params =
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

        val body = params._body()

        assertThat(body.feedbackId()).isEqualTo("feedback_id")
        assertThat(body.feedbackType()).isEqualTo("custom")
        assertThat(body.payload())
            .isEqualTo(
                FeedbackReplaceParams.Payload.builder()
                    .putAdditionalProperty("key", JsonValue.from("bar"))
                    .build()
            )
        assertThat(body.projectId()).isEqualTo("entity/project")
        assertThat(body.weaveRef()).isEqualTo("weave:///entity/project/object/name:digest")
        assertThat(body.id()).contains("018f1f2a-9c2b-7d3e-b5a1-8c9d2e4f6a7b")
        assertThat(body.annotationRef()).contains("weave:///entity/project/object/name:digest")
        assertThat(body.callRef()).contains("weave:///entity/project/call/call_id")
        assertThat(body.creator()).contains("Jane Smith")
        assertThat(body.runnableRef()).contains("weave:///entity/project/op/name:digest")
        assertThat(body.triggerRef()).contains("weave:///entity/project/object/name:digest")
        assertThat(body.wbUserId()).contains("wb_user_id")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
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
                .build()

        val body = params._body()

        assertThat(body.feedbackId()).isEqualTo("feedback_id")
        assertThat(body.feedbackType()).isEqualTo("custom")
        assertThat(body.payload())
            .isEqualTo(
                FeedbackReplaceParams.Payload.builder()
                    .putAdditionalProperty("key", JsonValue.from("bar"))
                    .build()
            )
        assertThat(body.projectId()).isEqualTo("entity/project")
        assertThat(body.weaveRef()).isEqualTo("weave:///entity/project/object/name:digest")
    }
}
