// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.calls

import com.weave.api.core.JsonValue
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CallStartParamsTest {

    @Test
    fun create() {
        CallStartParams.builder()
            .start(
                CallStartParams.Start.builder()
                    .attributes(
                        CallStartParams.Start.Attributes.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .inputs(
                        CallStartParams.Start.Inputs.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .opName("op_name")
                    .projectId("project_id")
                    .startedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .id("id")
                    .displayName("display_name")
                    .parentId("parent_id")
                    .threadId("thread_id")
                    .traceId("trace_id")
                    .turnId("turn_id")
                    .wbRunId("wb_run_id")
                    .wbRunStep(0L)
                    .wbUserId("wb_user_id")
                    .build()
            )
            .build()
    }

    @Test
    fun body() {
        val params =
            CallStartParams.builder()
                .start(
                    CallStartParams.Start.builder()
                        .attributes(
                            CallStartParams.Start.Attributes.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .inputs(
                            CallStartParams.Start.Inputs.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .opName("op_name")
                        .projectId("project_id")
                        .startedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .id("id")
                        .displayName("display_name")
                        .parentId("parent_id")
                        .threadId("thread_id")
                        .traceId("trace_id")
                        .turnId("turn_id")
                        .wbRunId("wb_run_id")
                        .wbRunStep(0L)
                        .wbUserId("wb_user_id")
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.start())
            .isEqualTo(
                CallStartParams.Start.builder()
                    .attributes(
                        CallStartParams.Start.Attributes.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .inputs(
                        CallStartParams.Start.Inputs.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .opName("op_name")
                    .projectId("project_id")
                    .startedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .id("id")
                    .displayName("display_name")
                    .parentId("parent_id")
                    .threadId("thread_id")
                    .traceId("trace_id")
                    .turnId("turn_id")
                    .wbRunId("wb_run_id")
                    .wbRunStep(0L)
                    .wbUserId("wb_user_id")
                    .build()
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            CallStartParams.builder()
                .start(
                    CallStartParams.Start.builder()
                        .attributes(
                            CallStartParams.Start.Attributes.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .inputs(
                            CallStartParams.Start.Inputs.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .opName("op_name")
                        .projectId("project_id")
                        .startedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.start())
            .isEqualTo(
                CallStartParams.Start.builder()
                    .attributes(
                        CallStartParams.Start.Attributes.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .inputs(
                        CallStartParams.Start.Inputs.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .opName("op_name")
                    .projectId("project_id")
                    .startedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )
    }
}
