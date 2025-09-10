// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.calls

import com.weave.api.core.JsonValue
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CallUpsertBatchParamsTest {

    @Test
    fun create() {
        CallUpsertBatchParams.builder()
            .addBatch(
                CallUpsertBatchParams.Batch.CallBatchStartMode.builder()
                    .req(
                        CallUpsertBatchParams.Batch.CallBatchStartMode.Req.builder()
                            .start(
                                CallUpsertBatchParams.Batch.CallBatchStartMode.Req.Start.builder()
                                    .attributes(
                                        CallUpsertBatchParams.Batch.CallBatchStartMode.Req.Start
                                            .Attributes
                                            .builder()
                                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                                            .build()
                                    )
                                    .inputs(
                                        CallUpsertBatchParams.Batch.CallBatchStartMode.Req.Start
                                            .Inputs
                                            .builder()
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
                    )
                    .mode("mode")
                    .build()
            )
            .build()
    }

    @Test
    fun body() {
        val params =
            CallUpsertBatchParams.builder()
                .addBatch(
                    CallUpsertBatchParams.Batch.CallBatchStartMode.builder()
                        .req(
                            CallUpsertBatchParams.Batch.CallBatchStartMode.Req.builder()
                                .start(
                                    CallUpsertBatchParams.Batch.CallBatchStartMode.Req.Start
                                        .builder()
                                        .attributes(
                                            CallUpsertBatchParams.Batch.CallBatchStartMode.Req.Start
                                                .Attributes
                                                .builder()
                                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                                .build()
                                        )
                                        .inputs(
                                            CallUpsertBatchParams.Batch.CallBatchStartMode.Req.Start
                                                .Inputs
                                                .builder()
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
                        )
                        .mode("mode")
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.batch())
            .containsExactly(
                CallUpsertBatchParams.Batch.ofCallBatchStartMode(
                    CallUpsertBatchParams.Batch.CallBatchStartMode.builder()
                        .req(
                            CallUpsertBatchParams.Batch.CallBatchStartMode.Req.builder()
                                .start(
                                    CallUpsertBatchParams.Batch.CallBatchStartMode.Req.Start
                                        .builder()
                                        .attributes(
                                            CallUpsertBatchParams.Batch.CallBatchStartMode.Req.Start
                                                .Attributes
                                                .builder()
                                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                                .build()
                                        )
                                        .inputs(
                                            CallUpsertBatchParams.Batch.CallBatchStartMode.Req.Start
                                                .Inputs
                                                .builder()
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
                        )
                        .mode("mode")
                        .build()
                )
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            CallUpsertBatchParams.builder()
                .addBatch(
                    CallUpsertBatchParams.Batch.CallBatchStartMode.builder()
                        .req(
                            CallUpsertBatchParams.Batch.CallBatchStartMode.Req.builder()
                                .start(
                                    CallUpsertBatchParams.Batch.CallBatchStartMode.Req.Start
                                        .builder()
                                        .attributes(
                                            CallUpsertBatchParams.Batch.CallBatchStartMode.Req.Start
                                                .Attributes
                                                .builder()
                                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                                .build()
                                        )
                                        .inputs(
                                            CallUpsertBatchParams.Batch.CallBatchStartMode.Req.Start
                                                .Inputs
                                                .builder()
                                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                                .build()
                                        )
                                        .opName("op_name")
                                        .projectId("project_id")
                                        .startedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                        .build()
                                )
                                .build()
                        )
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.batch())
            .containsExactly(
                CallUpsertBatchParams.Batch.ofCallBatchStartMode(
                    CallUpsertBatchParams.Batch.CallBatchStartMode.builder()
                        .req(
                            CallUpsertBatchParams.Batch.CallBatchStartMode.Req.builder()
                                .start(
                                    CallUpsertBatchParams.Batch.CallBatchStartMode.Req.Start
                                        .builder()
                                        .attributes(
                                            CallUpsertBatchParams.Batch.CallBatchStartMode.Req.Start
                                                .Attributes
                                                .builder()
                                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                                .build()
                                        )
                                        .inputs(
                                            CallUpsertBatchParams.Batch.CallBatchStartMode.Req.Start
                                                .Inputs
                                                .builder()
                                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                                .build()
                                        )
                                        .opName("op_name")
                                        .projectId("project_id")
                                        .startedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                        .build()
                                )
                                .build()
                        )
                        .build()
                )
            )
    }
}
